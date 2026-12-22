package com.example.gastrovotedavidns.ui.resenia

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.EXTRA_ID_BAR
import com.example.gastrovotedavidns.EXTRA_ID_RESENIA
import com.example.gastrovotedavidns.LOGRO_RUTA_COMPLETADA
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import com.example.gastrovotedavidns.notificaciones.notificarResenia
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ReseniaViewModel(application: Application, savedStateHandle: SavedStateHandle): AndroidViewModel(application){
    private val repositorio = GastroVoteRepository(application)

    //Obtenemos el id del bar
    private val barId: Int = savedStateHandle[EXTRA_ID_BAR] ?: -1

    private val reseniaId: Int = savedStateHandle[EXTRA_ID_RESENIA] ?: -1

    private val _reseniaEditar = MutableStateFlow<Resenia?>(null)
    val reseniaEditar : StateFlow<Resenia?> = _reseniaEditar.asStateFlow()

    init {
        if(reseniaId != -1){
            viewModelScope.launch {
                _reseniaEditar.value = repositorio.obtenerReseniaId(reseniaId)
            }
        }
    }



    val barConResenias: StateFlow<BarConResenas?> = repositorio.obtenerBarConResenia(barId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),null)





    fun publicar(fecha : Long, tamanio : String, precioFinal : Double, puntuacion : Int, calidadPrecio: Int, etiquetas : String, meGusta : Boolean, comentario : String){
        val resenia = Resenia(
            barId = barId,
            fecha = fecha,
            tamanio = tamanio,
            precioFinal = precioFinal,
            puntuacion = puntuacion,
            calidadPrecio =  calidadPrecio,
            etiquetas = etiquetas,
            meGusta = meGusta,
            comentario = comentario
        )

        //Si la reseniaEditar no es null, cogemos los valores y modificamos la resenia
        val original = _reseniaEditar.value
        if (original != null) {
            val modificada = original.copy(
                tamanio = tamanio,
                precioFinal = precioFinal,
                puntuacion = puntuacion,
                calidadPrecio = calidadPrecio,
                etiquetas = etiquetas,
                meGusta = meGusta,
                comentario = comentario
            )
            viewModelScope.launch {
                repositorio.modificarResenia(modificada)
                _guardado.value = true
            }
            return
        }

        viewModelScope.launch {
            val logros = repositorio.insertarResenia(resenia)

            //Añadimos esta parte para cuando se lance la rutina de insertar la resenia, se lance la notificacion, en el caso de tener logros que mostrar, se muestran junto a la notificacion
            if (PreferenciasApp(getApplication()).notificacionesActivas()) {
                notificarResenia(
                    context = getApplication(),
                    barId = barId,
                    reseniados = repositorio.totalBaresReseniados(),
                    total = repositorio.totalBaresRuta(),
                    rutaCompletada = LOGRO_RUTA_COMPLETADA in logros
                )
            }

            _logrosNuevos.value = logros
            _guardado.value = true
        }

    }

    //Necesitamos mapear cosas como los logros para saber cuando hay que tirar los dialgoos cuando los hayamos obtenido etc
    private val _logrosNuevos = MutableStateFlow<List<Int>>(emptyList())
    val logrosNuevos: StateFlow<List<Int>> = _logrosNuevos.asStateFlow()

    private val _guardado = MutableStateFlow(false)
    val guardado : StateFlow<Boolean> = _guardado.asStateFlow()





}


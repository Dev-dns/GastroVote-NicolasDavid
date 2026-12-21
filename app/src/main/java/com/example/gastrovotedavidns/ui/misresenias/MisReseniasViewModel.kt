package com.example.gastrovotedavidns.ui.misresenias

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MisReseniasViewModel(application: Application): AndroidViewModel(application){

    private val repositorio = GastroVoteRepository(application)

    //Tenemos que usar estas variables para la parte del filtro
    private val _barSeleccionado = MutableStateFlow<Int?>(null)
    val barSeleccionado: StateFlow<Int?> = _barSeleccionado.asStateFlow()

    fun seleccionarBar(barId: Int?) {
        _barSeleccionado.value = barId
    }

    //Gracias a combine, cuando algo ya sea las resenias de room o el filtro, se vuelven a ejecutar las consultas
    val misResenias: StateFlow<List<Resenia>> =
        combine(repositorio.misResenias, _barSeleccionado) { resenias, barId ->
            if (barId == null) resenias
            else resenias.filter { it.barId == barId } // Obtenemos solo las resenias cuyas barId sea el seleccionado
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bares : StateFlow<List<Bar>> = repositorio.bares
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())



    fun borrarResenia(resenia: Resenia){
        viewModelScope.launch {
            repositorio.borrarResenia(resenia)
        }
    }



}

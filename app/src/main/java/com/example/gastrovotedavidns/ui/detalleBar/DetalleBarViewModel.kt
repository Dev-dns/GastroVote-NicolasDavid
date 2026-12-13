package com.example.gastrovotedavidns.ui.detalleBar
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.EXTRA_ID_BAR
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DetalleBarViewModel(application: Application, savedStateHandle: SavedStateHandle): AndroidViewModel(application){

    private val repositorio = GastroVoteRepository(application)

    //Obtenemos el id del bar
    private val barId: Int = savedStateHandle[EXTRA_ID_BAR] ?: -1


    val barConResenias: StateFlow<BarConResenas?> = repositorio.obtenerBarConResenia(barId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),null)


    val media : StateFlow<Double?> = repositorio.obtenerPuntuacionMedia(barId).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),null)

    fun cambiarFavorito() {
        val bar = barConResenias.value?.bar ?: return
        viewModelScope.launch {
            repositorio.actualizarFavorito(bar.copy(favorito = !bar.favorito))
        }
    }



}
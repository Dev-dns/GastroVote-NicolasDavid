package com.example.gastrovotedavidns
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application): AndroidViewModel(application){


    private val repositorio = GastroVoteRepository(application)

    //Inicializamos la carga inicial nada más arrancar la app para no arrancar
    init {
        viewModelScope.launch { repositorio.cargarDatosIniciales(getApplication()) }
    }


    val numeroBaresDistintosReseniados: StateFlow<Int> = repositorio.baresDistintosReseniados
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),0)

    val totalBares : StateFlow<Int> = repositorio.totalBares.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),-1)




}
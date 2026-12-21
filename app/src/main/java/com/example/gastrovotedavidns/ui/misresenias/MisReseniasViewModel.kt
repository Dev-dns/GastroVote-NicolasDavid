package com.example.gastrovotedavidns.ui.misresenias

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.Resenia
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MisReseniasViewModel(application: Application): AndroidViewModel(application){

    private val repositorio = GastroVoteRepository(application)

    val misResenias : StateFlow<List<Resenia>> = repositorio.misResenias
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bares : StateFlow<List<Bar>> = repositorio.bares
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())


}

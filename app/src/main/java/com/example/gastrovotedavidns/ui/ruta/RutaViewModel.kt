package com.example.gastrovotedavidns.ui.ruta

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.data.database.entidades.Bar
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class RutaViewModel(application: Application): AndroidViewModel(application){
    private val repositorio = GastroVoteRepository(application)

    val baresConResenias: StateFlow<List<BarConResenas>> = repositorio.baresConResenias
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),
            emptyList())






}
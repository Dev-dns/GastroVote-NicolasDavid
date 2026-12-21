package com.example.gastrovotedavidns.ui.logros

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.data.database.entidades.Logro
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class LogrosViewModel(application: Application): AndroidViewModel(application){

    private val repositorio = GastroVoteRepository(application)

    val logros : StateFlow<List<Logro>> = repositorio.logros
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}

package com.example.gastrovotedavidns.ui.favoritos

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gastrovotedavidns.data.database.entidades.BarConResenas
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class FavoritosViewModel(application: Application): AndroidViewModel(application){

    private val repositorio = GastroVoteRepository(application)

    val favoritos : StateFlow<List<BarConResenas>> = repositorio.favoritos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}

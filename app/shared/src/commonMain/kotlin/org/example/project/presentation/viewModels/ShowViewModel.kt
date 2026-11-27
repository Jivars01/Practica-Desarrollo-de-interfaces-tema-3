package org.example.project.presentation.viewModels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.example.project.presentation.states.ShowUiState

class ShowViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ShowUiState())

    val uiState: StateFlow<ShowUiState> = _uiState.asStateFlow()
}
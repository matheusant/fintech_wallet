package com.estudos.fintechwallet.ui.demo

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class DemoUiState(val isExplanationVisible: Boolean = false)

@HiltViewModel
class DemoViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(DemoUiState())
    val uiState: StateFlow<DemoUiState> = _uiState.asStateFlow()

    fun toggleExplanation() {
        _uiState.update { state ->
            state.copy(isExplanationVisible = !state.isExplanationVisible)
        }
    }
}

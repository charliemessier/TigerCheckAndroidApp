package edu.auburn.tigercheck.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.auburn.tigercheck.data.TemplateDto
import edu.auburn.tigercheck.network.TemplateApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface TemplateUiState {
    data object Loading : TemplateUiState
    data class Loaded(val template: TemplateDto) : TemplateUiState
    data class Error(val message: String) : TemplateUiState
}

class TemplateViewModel : ViewModel() {
    private val _state = MutableStateFlow<TemplateUiState>(TemplateUiState.Loading)
    val state: StateFlow<TemplateUiState> = _state

    fun loadTemplate(templateId: Int) {
        _state.value = TemplateUiState.Loading
        viewModelScope.launch {
            try {
                val tmpl = TemplateApi.service.getTemplate(templateId)
                _state.value = TemplateUiState.Loaded(tmpl)
            } catch (e: Exception) {
                _state.value = TemplateUiState.Error(e.message ?: "Network error")
            }
        }
    }
}

package com.harshvardhan.kotlindemoapp.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.harshvardhan.kotlindemoapp.domain.model.DemoItem
import com.harshvardhan.kotlindemoapp.domain.usecase.GetItems
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = false,
    val items: List<DemoItem> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getItems: GetItems
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isLoading = true)
            runCatching { getItems() }
                .onSuccess { items -> _uiState.value = HomeUiState(items = items) }
                .onFailure { e -> Log.e("HomeViewModel", "Fetch failed", e)   // <-- add this
                    _uiState.value = HomeUiState(error = e.message) }
        }
    }
}

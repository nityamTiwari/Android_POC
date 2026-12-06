package com.ferrytech.android_poc.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.ferrytech.android_poc.ui.data.CounterUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ComposeViewModel : ViewModel(){

    private val _count = MutableStateFlow(CounterUiState())
    val count : StateFlow<CounterUiState> = _count.asStateFlow()

    fun increment() {
        _count.update {
            it.copy(
                count = it.count + 1
            )
        }

    }

    fun decrement(){
        _count.update { current ->
            if (current.count > 0) {
                current.copy(
                    count = current.count - 1
                )
            } else {
                current
            }
        }
    }

}
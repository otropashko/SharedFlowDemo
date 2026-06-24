package com.example.sharedflowdemo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class DemoViewModel : ViewModel() {

    // 1. Создаём MutableSharedFlow (приватный)
    private val _sharedFlow = MutableSharedFlow<Int>()
    // 2. Экспонируем неизменяемый SharedFlow
    val sharedFlow: SharedFlow<Int> = _sharedFlow.asSharedFlow()

    init {
        // Запускаем генерацию значений при создании ViewModel
        sharedFlowInit()
    }

    private fun sharedFlowInit() {
        viewModelScope.launch {
            for (i in 1..1000) {
                delay(2000)      // каждые 2 секунды
                _sharedFlow.emit(i)
            }
        }
    }
}
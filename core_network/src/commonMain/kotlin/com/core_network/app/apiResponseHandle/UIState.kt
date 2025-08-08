package com.core_network.app.apiResponseHandle

sealed class UIState {
    object Loading : UIState()
    object Idle : UIState()
    object Success : UIState()
    data class Error(val message: String, val errorCode: Int) : UIState()
}
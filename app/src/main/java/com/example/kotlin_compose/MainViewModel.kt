package com.example.kotlin_compose

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _textFieldState = MutableLiveData("")
    val textFieldState: LiveData<String> = _textFieldState

    fun onTextChanged(newText: String) {
        _textFieldState.value = newText
    }
}
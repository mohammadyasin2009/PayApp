package com.example.payapp.panel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TopPage_ViewModel: ViewModel() {
    var panel by  mutableStateOf(false)

    fun Panel(){
        panel = !panel
    }
}
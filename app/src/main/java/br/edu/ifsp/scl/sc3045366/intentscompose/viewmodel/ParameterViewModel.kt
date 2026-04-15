package br.edu.ifsp.scl.sc3045366.intentscompose.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ParameterViewModel : ViewModel() {
    var parameter by mutableStateOf("Not set yet!!!")
        private set

    fun updateParameter(newParam: String) {
        parameter = newParam
    }
}

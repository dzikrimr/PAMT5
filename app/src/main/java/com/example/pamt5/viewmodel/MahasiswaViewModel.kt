package com.example.pamt5.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class MahasiswaData(
    val nim: String = "",
    val nama: String = "",
    val email: String = ""
)

class MahasiswaViewModel : ViewModel() {

    private val _mahasiswaData = MutableStateFlow(MahasiswaData())
    val mahasiswaData: StateFlow<MahasiswaData> = _mahasiswaData.asStateFlow()

    fun updateNim(nim: String) {
        _mahasiswaData.value = _mahasiswaData.value.copy(nim = nim)
    }

    fun updateNama(nama: String) {
        _mahasiswaData.value = _mahasiswaData.value.copy(nama = nama)
    }

    fun updateEmail(email: String) {
        _mahasiswaData.value = _mahasiswaData.value.copy(email = email)
    }

    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
package com.example.pamt5.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pamt5.viewmodel.MahasiswaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDaftar(
    viewModel: MahasiswaViewModel,
    onSimpanClick: () -> Unit
) {
    val mahasiswaData by viewModel.mahasiswaData.collectAsState()
    var emailError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Pendaftaran",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = mahasiswaData.nim,
            onValueChange = {
                if (it.all { char -> char.isDigit() }) {
                    viewModel.updateNim(it)
                }
            },
            label = { Text("NIM") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = mahasiswaData.nama,
            onValueChange = { viewModel.updateNama(it) },
            label = { Text("Nama") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = mahasiswaData.email,
            onValueChange = {
                viewModel.updateEmail(it)
                emailError = it.isNotEmpty() && !viewModel.isValidEmail(it)
            },
            label = { Text("Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            isError = emailError,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        )

        Button(
            onClick = {
                if (viewModel.isValidEmail(mahasiswaData.email)) {
                    onSimpanClick()
                } else {
                    emailError = true
                }
            },
            enabled = mahasiswaData.nim.isNotEmpty() &&
                    mahasiswaData.nama.isNotEmpty() &&
                    mahasiswaData.email.isNotEmpty() &&
                    !emailError,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SIMPAN")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HalamanDaftarPreview() {
    HalamanDaftar(
        viewModel = viewModel(),
        onSimpanClick = {}
    )
}
package com.example.pamt5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pamt5.screens.HalamanDaftar
import com.example.pamt5.screens.HalamanDetail
import com.example.pamt5.screens.HalamanLogin
import com.example.pamt5.viewmodel.MahasiswaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val viewModel: MahasiswaViewModel = viewModel()

                    NavHost(navController = navController, startDestination = "login") {
                        composable("login") {
                            HalamanLogin(
                                onLoginClick = { navController.navigate("detail") },
                                onDaftarClick = { navController.navigate("daftar") }
                            )
                        }
                        composable("detail") {
                            val mahasiswaData by viewModel.mahasiswaData.collectAsState()
                            HalamanDetail(
                                nim = mahasiswaData.nim,
                                nama = mahasiswaData.nama,
                                onDaftarClick = { navController.navigate("daftar") }
                            )
                        }
                        composable("daftar") {
                            HalamanDaftar(
                                viewModel = viewModel,
                                onSimpanClick = {
                                    navController.navigate("detail")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
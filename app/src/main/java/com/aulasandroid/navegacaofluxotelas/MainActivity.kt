package com.aulasandroid.navegacaofluxotelas

import android.R.attr.name
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aulasandroid.navegacaofluxotelas.screens.LoginScreen
import com.aulasandroid.navegacaofluxotelas.screens.MenuScreen
import com.aulasandroid.navegacaofluxotelas.screens.PedidosScreen
import com.aulasandroid.navegacaofluxotelas.screens.PerfilScreen
import com.aulasandroid.navegacaofluxotelas.ui.theme.NavegacaoFluxoTelasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacaoFluxoTelasTheme {
                    Scaffold(modifier = Modifier .fillMaxSize()) { innerPadding ->

                        val navController = rememberNavController()

                        NavHost(
                            navController = navController,
                            startDestination = "login"
                        ){
                            composable(route = "login") { LoginScreen(navController = navController) }
                            composable(route = "menu") { MenuScreen(navController = navController) }

                            composable(route = "perfil/{nome}") {
                                val nome = it.arguments?.getString("nome")
                                PerfilScreen(
                                    navController = navController,
                                    nome = nome!!
                                )}

                            composable(
                                route = "pedidos?numeroPedidos={numeroPedidos}",
                                arguments = listOf(
                                    navArgument( "numeroPedidos") {
                                        defaultValue = "Sem Pedidos"
                                    }

                                )) {
                                val numeroPedidos = it.arguments?.getString("numeroPedidos")
                                PedidosScreen(
                                    navController = navController,
                                    numeroPedidos!!) }
                        }
//                        LoginScreen()
//                        MenuScreen()
////                        PerfilScreen()
//                        PedidosScreen()
                    }
                }
            }
        }
    }


package com.example.trakta

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainUsers : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Ya no necesitas setContentView(R.layout...) si vas a usar setContent de Compose

        val userEstado = mutableStateOf<UserList?>(null)

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getUserList()
                userEstado.value = response
            } catch (e: Exception) {
                Log.e("API_TRAKTA", "Error: $e")
            }

            setContent {
                MaterialTheme {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        // Llamamos a la pantalla principal de esta Activity
                        PantallaUsuarios(userEstado.value, onVolver = { finish() })
                    }
                }
            }
        }
    }

    @Composable
    fun PantallaUsuarios(response: UserList?, onVolver: () -> Unit) {
        // Usamos una Column principal para que el botón esté arriba y la lista abajo
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            // 1. EL BOTÓN DE VOLVER (Ahora en Compose)
            Button(
                onClick = onVolver,
                modifier = Modifier.padding(top = 48.dp)
            ) {
                Text("Volver a Principal")
            }

            // 2. LA LISTA DE USUARIOS
            if (response == null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                // Usamos LazyColumn si la lista es larga (es más eficiente)
                LazyColumn {
                    val usuarios = response.data
                    items(usuarios) { user ->
                        ImprimirUsuario(user)
                        HorizontalDivider() // Una línea separadora
                    }
                }
            }
        }
    }

    @Composable
    fun ImprimirUsuario(userData: UserData) {
        Column(modifier = Modifier.padding(vertical = 8.dp)) {
            Text(text = userData.name, style = MaterialTheme.typography.headlineSmall)
            Text(text = userData.email, style = MaterialTheme.typography.bodyMedium)
            Text(text = "Edad: ${userData.age}", style = MaterialTheme.typography.bodySmall)
        }
    }

}
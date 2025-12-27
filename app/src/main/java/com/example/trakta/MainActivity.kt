package com.example.trakta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Creamos una variable reactiva para guardar el post
        val postEstado = mutableStateOf<Post?>(null)

        // Llamamos a la API
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getPost()
                postEstado.value = response // Actualizamos el estado
            } catch (e: Exception) {
                // Manejo de error básico
            }
        }

        // Definimos la UI
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Pasamos el estado a nuestra función de pantalla
                    PantallaPrincipal(postEstado.value)
                }
            }
        }
    }
}

@Composable
fun PantallaPrincipal(post: Post?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        if (post == null) {
            // Mientras cargamos...
            CircularProgressIndicator()
            Text(text = "Cargando datos...", modifier = Modifier.padding(top = 16.dp))
        } else {
            // Cuando los datos llegan
            Text(
                text = "ID: ${post.id}",
                style = MaterialTheme.typography.labelSmall
            )
            Text(
                text = post.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = post.body,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
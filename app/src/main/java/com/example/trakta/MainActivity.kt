package com.example.trakta

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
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
        setContentView(R.layout.activity_main)

        // 1. Buscamos el botón por su ID
        val miBoton = findViewById<Button>(R.id.usuarios)

        // 2. Escuchamos el evento de clic
        miBoton.setOnClickListener {
            // 3. Creamos el Intent: (Desde donde estamos, A donde vamos)
            val intent = Intent(this, MainUsers::class.java)

            // 4. Iniciamos la nueva actividad
            startActivity(intent)
        }

        // Creamos una variable reactiva para guardar el response
//        val userEstado = mutableStateOf<UserList?>(null)

        // Llamamos a la API
//        lifecycleScope.launch {
//            try {
//                val response = RetrofitClient.instance.getUserList()
//                userEstado.value = response // Actualizamos el estado
//            } catch (e: Exception) {
//                Log.d("API_TRAKTA", "Respuesta: $e")
//            }
//
//            // Definimos la UI
//        setContent {
//            MaterialTheme {
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colorScheme.background
//                ) {
//                    // Pasamos el estado a nuestra función de pantalla
//                    PantallaPrincipal(userEstado.value)
//
//                }
//            }
//        }
//    }
}

//@Composable
//fun PantallaPrincipal(user: List<UserList>?) {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp),
//        verticalArrangement = Arrangement.Center
//    ) {
//        if (user == null) {
//            // Mientras cargamos...
//            CircularProgressIndicator()
//            Text(text = "Cargando datos...", modifier = Modifier.padding(top = 16.dp))
//        }
//        else {
//
//            if (user.code == 200){
//                if (user.success){
//
//                    Text(
//                        text = user.message,
//                        style = MaterialTheme.typography.headlineMedium,
//                        color = MaterialTheme.colorScheme.primary
//                    )
//                    Spacer(modifier = Modifier.height(16.dp))
//                    Text(
//                        text = user.timestamp,
//                        style = MaterialTheme.typography.bodyLarge
//                    )
//                    Text(
//                        text = user.data.name,
//                        style = MaterialTheme.typography.headlineMedium,
//                        color = MaterialTheme.colorScheme.primary
//                    )
//                    Text(
//                        text = user.data.email,
//                        style = MaterialTheme.typography.bodyLarge
//                    )
//                    Text(
//                        text = " ${user.data.age}",
//                        style = MaterialTheme.typography.bodyLarge
//                    )
//
//                } else {
//                    Text(
//                        text = "Usuario no Encontrado",
//                        style = MaterialTheme.typography.headlineMedium,
//                        color = MaterialTheme.colorScheme.primary)
//                }
//
//            } else {
//                Text(
//                text = "Usuario no Encontrado",
//                style = MaterialTheme.typography.headlineMedium,
//                color = MaterialTheme.colorScheme.primary)
//            }
//        }
//    }
//}

}
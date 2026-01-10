package com.example.trakta

import android.R
import java.util.ArrayList

// Representa el objeto interno dentro de "data"
data class UserData(
    val id: Int,
    val name: String,
    val age: Int,
    val email: String
)

// Representa la respuesta completa del servidor
data class UserResponse(
    val code: Int,
    val message: String,
    val success: Boolean,
    val timestamp: String,
    val data: UserData // Aquí conectamos con el objeto interno
)

data class UserList(
    val code: Int,
    val message: String,
    val success: Boolean,
    val timestamp: String,
    val data: ArrayList<UserData>

)
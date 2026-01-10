package com.example.trakta

import retrofit2.http.GET

interface ApiService {
    // La parte final de la URL
    //@GET("posts/1")
    //suspend fun getPost(): Post

    @GET("user/1")
    suspend fun getUserById(): UserResponse

    @GET("user/all")
    suspend fun getUserList(): UserList
}
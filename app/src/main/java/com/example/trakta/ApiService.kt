package com.example.trakta

import retrofit2.http.GET

interface ApiService {

    @GET("user/1")
    suspend fun getUserById(): UserResponse

    @GET("user/all")
    suspend fun getUserList(): UserList
}
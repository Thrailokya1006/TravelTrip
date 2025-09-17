package com.example.traveltrip.data.remote

import com.example.traveltrip.data.model.LoginRequest
import com.example.traveltrip.data.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
}

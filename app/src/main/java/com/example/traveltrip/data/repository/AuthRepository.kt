package com.example.traveltrip.data.repository

import com.example.traveltrip.data.model.LoginRequest
import com.example.traveltrip.data.remote.RetrofitInstance

class AuthRepository {
    suspend fun login(username: String, password: String) =
        RetrofitInstance.api.login(LoginRequest(username, password))
}

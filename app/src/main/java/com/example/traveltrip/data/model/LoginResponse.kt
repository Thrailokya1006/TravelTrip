package com.example.traveltrip.data.model

data class LoginResponse(
    val jwt_token: String?,
    val error_msg: String?
)

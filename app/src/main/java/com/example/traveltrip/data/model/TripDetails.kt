package com.example.traveltrip.data.model

data class TripDetails(
    var name: String = "",
    var startLocation: String = "",
    var endLocation: String = "",
    var startDate: String = "",
    var endDate: String = "",
    var adults: Int = 1,
    var children: Int = 0,
    var infants: Int = 0,
    var travelAssistanceNeeded: Boolean = false,
    var assistanceOption: String? = null
)

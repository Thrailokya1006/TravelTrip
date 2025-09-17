package com.example.traveltrip.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.traveltrip.data.model.TripDetails

// Booking steps used across the multi-step flow
enum class BookingStep {
    YOUR_DETAILS,
    DATE_SELECTION,
    GUESTS,
    TRAVEL_ASSISTANCE,
    CONFIRMATION,
    CONFIRMED
}

class BookingViewModel : ViewModel() {

    // central data holder
    val tripDetails = mutableStateOf(TripDetails())

    // visible step
    val currentStep = mutableStateOf(BookingStep.YOUR_DETAILS)

    // convenience states for dates (kept in sync with tripDetails)
    val startDate = mutableStateOf(tripDetails.value.startDate)
    val endDate = mutableStateOf(tripDetails.value.endDate)

    // an error message store (optional, used by screens)
    val errorMessage = mutableStateOf("")

    // --- Your Details setters (keeps tripDetails updated) ---
    fun setName(value: String) {
        tripDetails.value = tripDetails.value.copy(name = value)
    }

    fun setStartLocation(value: String) {
        tripDetails.value = tripDetails.value.copy(startLocation = value)
    }

    fun setEndLocation(value: String) {
        tripDetails.value = tripDetails.value.copy(endLocation = value)
    }

    // --- Date setters (also update tripDetails) ---
    fun setStartDate(value: String) {
        startDate.value = value
        tripDetails.value = tripDetails.value.copy(startDate = value)
    }

    fun setEndDate(value: String) {
        endDate.value = value
        tripDetails.value = tripDetails.value.copy(endDate = value)
    }

    // --- Guests (min limits enforced) ---
    fun setAdults(value: Int) {
        val v = if (value < 1) 1 else value
        tripDetails.value = tripDetails.value.copy(adults = v)
    }
    fun incrementAdults() = setAdults(tripDetails.value.adults + 1)
    fun decrementAdults() = setAdults(tripDetails.value.adults - 1)

    fun setChildren(value: Int) {
        val v = if (value < 0) 0 else value
        tripDetails.value = tripDetails.value.copy(children = v)
    }
    fun incrementChildren() = setChildren(tripDetails.value.children + 1)
    fun decrementChildren() = setChildren(tripDetails.value.children - 1)

    fun setInfants(value: Int) {
        val v = if (value < 0) 0 else value
        tripDetails.value = tripDetails.value.copy(infants = v)
    }
    fun incrementInfants() = setInfants(tripDetails.value.infants + 1)
    fun decrementInfants() = setInfants(tripDetails.value.infants - 1)

    // --- Travel assistance ---
    fun setTravelAssistanceNeeded(value: Boolean) {
        tripDetails.value = tripDetails.value.copy(travelAssistanceNeeded = value)
        if (!value) setAssistanceOption(null)
    }
    fun setAssistanceOption(option: String?) {
        tripDetails.value = tripDetails.value.copy(assistanceOption = option)
    }

    // --- Navigation helpers ---
    fun setStep(step: BookingStep) {
        currentStep.value = step
    }

    fun goToNextStep() {
        errorMessage.value = ""
        when (currentStep.value) {
            BookingStep.YOUR_DETAILS -> currentStep.value = BookingStep.DATE_SELECTION
            BookingStep.DATE_SELECTION -> currentStep.value = BookingStep.GUESTS
            BookingStep.GUESTS -> currentStep.value = BookingStep.TRAVEL_ASSISTANCE
            BookingStep.TRAVEL_ASSISTANCE -> currentStep.value = BookingStep.CONFIRMATION
            BookingStep.CONFIRMATION -> currentStep.value = BookingStep.CONFIRMED
            else -> {}
        }
    }

    fun goToPreviousStep() {
        errorMessage.value = ""
        when (currentStep.value) {
            BookingStep.DATE_SELECTION -> currentStep.value = BookingStep.YOUR_DETAILS
            BookingStep.GUESTS -> currentStep.value = BookingStep.DATE_SELECTION
            BookingStep.TRAVEL_ASSISTANCE -> currentStep.value = BookingStep.GUESTS
            BookingStep.CONFIRMATION -> currentStep.value = BookingStep.TRAVEL_ASSISTANCE
            else -> {}
        }
    }

    // reset everything
    fun resetBooking() {
        tripDetails.value = TripDetails()
        startDate.value = ""
        endDate.value = ""
        currentStep.value = BookingStep.YOUR_DETAILS
        errorMessage.value = ""
    }
}

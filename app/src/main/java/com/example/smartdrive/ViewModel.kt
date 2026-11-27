package com.example.smartdrive

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class VehicleViewModel(
    application: Application
): AndroidViewModel(application){

    private val viewModelState = MutableStateFlow(
        MyViewModelState(
            isLoading = false
        )
    )

    val uiState = viewModelState
        .map { it.uiState() }
        .stateIn(viewModelScope, SharingStarted.Eagerly, viewModelState.value.uiState())

    private val repository = Repository(application)

    fun readVehicleSpeed(){
        viewModelState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val speed = repository.getVehicleSpeed()

                viewModelState.update {
                    it.copy(
                        isLoading = false,
                        speedKmh = speed
                    )
                }
            } catch (e: CancellationException){
                throw e
            } catch (e: SecurityException){
                viewModelState.update {
                    it.copy(
                        speedKmh = null,
                        isLoading = false,
                        errorMessage = "Vehicle speed permission denied"
                    )
                }
            } catch (e: Exception){
                viewModelState.update {
                    it.copy(
                        speedKmh = null,
                        isLoading = false,
                        errorMessage = e.message ?: "Vehicle data unavailable"
                    )
                }
            }
        }
    }

    fun selectDestination(
        destination: HomeDestination
    ) {
        viewModelState.update {
            it.copy(destination = destination)
        }
    }

    fun changeTemperature(change: Int) {
        viewModelState.update {
            it.copy(
                temperature = (it.temperature + change).coerceIn(16, 30)
            )
        }
    }

    fun changeFanSpeed(speed: Int) {
        viewModelState.update {
            it.copy(
                fanSpeed = speed.coerceIn(0, 7)
            )
        }
    }

    fun toggleAc() {
        viewModelState.update {
            it.copy(isAcOn = !it.isAcOn)
        }
    }

    fun togglePlayback() {
        viewModelState.update {
            it.copy(isPlaying = !it.isPlaying)
        }
    }

    fun updateSetupRestriction(
        restricted: Boolean
    ) {
        viewModelState.update {
            it.copy(
                isSetupRestricted = restricted
            )
        }
    }
}

data class MyViewModelState(
    val isLoading: Boolean = false,
    val speedKmh: Float? = null,
    val errorMessage: String? = null,
    val destination: HomeDestination = HomeDestination.HOME,
    val batteryPercent: Int? = 84,
    val gear: String = "P",
    val temperature: Int = 22,
    val fanSpeed: Int = 3,
    val isAcOn: Boolean = true,
    val isPlaying: Boolean = false,
    val trackName: String = "Road Trip Mix",
    val isSetupRestricted: Boolean = false
) {
    fun uiState() = MyUiState(
        isLoading = isLoading,
        speedKmh = speedKmh,
        errorMessage = errorMessage,
        destination = destination,
        batteryPercent = batteryPercent,
        gear = gear,
        temperature = temperature,
        fanSpeed = fanSpeed,
        isAcOn = isAcOn,
        isPlaying = isPlaying,
        trackName = trackName,
        isSetupRestricted = isSetupRestricted
    )
}

data class MyUiState(
    val isLoading: Boolean?,
    val speedKmh: Float?,
    val errorMessage: String?,
    val destination: HomeDestination,
    val batteryPercent: Int?,
    val gear: String,
    val temperature: Int,
    val fanSpeed: Int,
    val isAcOn: Boolean,
    val isPlaying: Boolean,
    val trackName: String,
    val isSetupRestricted: Boolean
)

enum class HomeDestination(
    val title: String
) {
    HOME("Home"),
    NAVIGATION("Navigation"),
    MEDIA("Media"),
    VEHICLE("Vehicle"),
    SETTINGS("Settings")
}
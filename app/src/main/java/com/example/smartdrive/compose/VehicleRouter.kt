package com.example.smartdrive.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.smartdrive.VehicleViewModel

@Composable
fun VehicleRouter(
    viewModel: VehicleViewModel
){
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    DashBoardScreen(
        state = state,
        onSelectDestination = { viewModel.selectDestination(it) },
        onTogglePlayback = { viewModel.togglePlayback() },
        onChangeTemperature = { viewModel.changeTemperature(it) },
        onChangeFanSpeed = { viewModel.changeFanSpeed(it) },
        onToggleAc = { viewModel.toggleAc() }
    )
}
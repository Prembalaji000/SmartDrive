package com.example.smartdrive.compose

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smartdrive.HomeDestination
import com.example.smartdrive.MyUiState

@SuppressLint("DefaultLocale")
@Composable
fun VehicleDashboardScreen(
    uiState: MyUiState,
    onReadSpeed: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101820))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "SMART DRIVE",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = "Vehicle Speed",
            color = Color.LightGray,
            fontSize = 20.sp
        )

        Text(
            text = uiState.speedKmh?.let {
                String.format("%.1f", it)
            } ?: "--",
            fontSize = 80.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF63C5FF)
        )

        Text(
            text = "km/h",
            color = Color.LightGray,
            fontSize = 20.sp
        )

        Spacer(Modifier.height(24.dp))

        if (uiState.isLoading == true) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = onReadSpeed
            ) {
                Text("Read Vehicle Speed")
            }
        }

        uiState.errorMessage?.let { message ->
            Spacer(Modifier.height(16.dp))

            Text(
                text = message,
                color = Color(0xFFFF8080)
            )
        }
    }
}

@Preview
@Composable
fun DashBoardScreenPreview(){
    DashBoardScreen(
        state = MyUiState(
            isLoading = false,
            speedKmh = null,
            errorMessage = null,
            destination = HomeDestination.HOME,
            batteryPercent = 80,
            gear = "P",
            temperature = 22,
            fanSpeed = 3,
            isAcOn = false,
            isPlaying = false,
            trackName = "Road trip mix",
            isSetupRestricted = false
        ),
        onSelectDestination = {},
        onToggleAc = {},
        onTogglePlayback = {},
        onChangeTemperature = {},
        onChangeFanSpeed = {}
    )
}

@Composable
fun DashBoardScreen(
    state: MyUiState,
    onSelectDestination: (HomeDestination) -> Unit,
    onTogglePlayback: () -> Unit,
    onChangeTemperature: (Int) -> Unit,
    onChangeFanSpeed: (Int) -> Unit,
    onToggleAc: () -> Unit,
){
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .safeDrawingPadding()
    ) {

        val isWide = maxWidth >= 840.dp

        if (isWide) {
            Row(
                modifier = Modifier.fillMaxSize()
            ) {
                AutomotiveNavigation(
                    selected = state.destination,
                    onSelected = onSelectDestination
                )
                HomeContent(
                    state = state,
                    isWide = true,
                    modifier = Modifier.weight(1f),
                    onTogglePlayback = onTogglePlayback,
                    onChangeTemperature = onChangeTemperature,
                    onChangeFanSpeed = onChangeFanSpeed,
                    onToggleAc = onToggleAc
                )
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                HomeContent(
                    state = state,
                    isWide = false,
                    modifier = Modifier.weight(1f),
                    onTogglePlayback = onTogglePlayback,
                    onChangeTemperature = onChangeTemperature,
                    onChangeFanSpeed = onChangeFanSpeed,
                    onToggleAc = onToggleAc
                )
                CompactNavigation(
                    selected = state.destination,
                    onSelected = onSelectDestination
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun HomeContentPreview(){
    HomeContent(
        state = MyUiState(
            isLoading = false,
            speedKmh = null,
            errorMessage = null,
            destination = HomeDestination.HOME,
            batteryPercent = 80,
            gear = "P",
            temperature = 22,
            fanSpeed = 3,
            isAcOn = false,
            isPlaying = false,
            trackName = "Road trip mix",
            isSetupRestricted = false
        ),
        isWide = false,
        onToggleAc = {},
        onTogglePlayback = {},
        onChangeTemperature = {},
        onChangeFanSpeed = {}
    )
}

@Composable
fun HomeContent(
    state: MyUiState,
    isWide: Boolean,
    modifier: Modifier = Modifier,
    onTogglePlayback: () -> Unit,
    onChangeTemperature: (Int) -> Unit,
    onChangeFanSpeed: (Int) -> Unit,
    onToggleAc: () -> Unit,
) {

    Column(
        modifier = modifier
            .fillMaxHeight()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "SMART DRIVE",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(
                    rememberScrollState()
                ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when (state.destination) {
                HomeDestination.HOME -> {
                    if (isWide) {
                        Row(
                            horizontalArrangement =
                                Arrangement.spacedBy(16.dp)
                        ) {
                            VehicleStatusCard(
                                speed = state.speedKmh,
                                battery = state.batteryPercent,
                                gear = state.gear,
                                modifier = Modifier.weight(1f)
                            )

                            MediaCard(
                                trackName = state.trackName,
                                isPlaying = state.isPlaying,
                                onPlayPause = onTogglePlayback,
                                modifier = Modifier.weight(1f)
                            )
                        }

                    } else {
                        VehicleStatusCard(
                            speed = state.speedKmh,
                            battery = state.batteryPercent,
                            gear = state.gear,
                            modifier = Modifier.fillMaxWidth()
                        )

                        MediaCard(
                            trackName = state.trackName,
                            isPlaying = state.isPlaying,
                            onPlayPause = onTogglePlayback,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                HomeDestination.MEDIA -> {
                    MediaCard(
                        trackName = state.trackName,
                        isPlaying = state.isPlaying,
                        onPlayPause = onTogglePlayback,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                HomeDestination.VEHICLE -> {
                    VehicleStatusCard(
                        speed = state.speedKmh,
                        battery = state.batteryPercent,
                        gear = state.gear,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                HomeDestination.NAVIGATION -> {
                    Text("Navigation — Coming soon")
                }

                HomeDestination.SETTINGS -> {
                    if (state.isSetupRestricted) {
                        Text(
                            "Setup unavailable in the " + "current driving context"
                        )
                    } else {
                        Text("Vehicle Settings")
                    }
                }
            }
        }

        ClimateControlBar(
            temperature = state.temperature,
            fanSpeed = state.fanSpeed,
            isAcOn = state.isAcOn,
            onTemperatureChange = onChangeTemperature,
            onFanSpeedChange = onChangeFanSpeed,
            onToggleAc = onToggleAc
        )
    }
}





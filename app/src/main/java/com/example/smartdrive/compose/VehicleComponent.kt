package com.example.smartdrive.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smartdrive.HomeDestination
import kotlin.math.roundToInt

@Composable
fun VehicleStatusCard(
    speed: Float?,
    battery: Int?,
    gear: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp)
    ) {

        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement =
                Arrangement.spacedBy(24.dp)
        ) {

            Text(
                text = "Vehicle Status",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                VehicleMetric(
                    label = "Speed",
                    value = speed?.let {
                        "%.0f".format(it)
                    } ?: "--",
                    unit = "km/h"
                )

                VehicleMetric(
                    label = "Battery",
                    value = battery?.toString()
                        ?: "--",
                    unit = "%"
                )

                VehicleMetric(
                    label = "Gear",
                    value = gear,
                    unit = ""
                )
            }
        }
    }
}

@Composable
fun VehicleMetric(
    label: String,
    value: String,
    unit: String
) {

    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = label,
            fontSize = 16.sp
        )

        Text(
            text = value,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = unit,
            fontSize = 16.sp
        )
    }
}

@Composable
fun MediaCard(
    trackName: String,
    isPlaying: Boolean,
    onPlayPause: () -> Unit,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp)
    ) {

        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Now Playing",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = trackName,
                fontSize = 20.sp
            )

            Button(
                onClick = onPlayPause,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 76.dp)
            ) {

                Text(
                    text = if (isPlaying) {
                        "Pause"
                    } else {
                        "Play"
                    },
                    fontSize = 20.sp
                )
            }
        }
    }
}

@Composable
fun ClimateControlBar(
    temperature: Int,
    fanSpeed: Int,
    isAcOn: Boolean,
    onTemperatureChange: (Int) -> Unit,
    onFanSpeedChange: (Int) -> Unit,
    onToggleAc: () -> Unit
) {

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),

                verticalAlignment =
                    Alignment.CenterVertically,

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                FilledTonalButton(
                    onClick = {
                        onTemperatureChange(-1)
                    },
                    modifier = Modifier.size(76.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("-", fontSize = 30.sp)
                }

                Text(
                    text = "$temperature°C",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                FilledTonalButton(
                    onClick = {
                        onTemperatureChange(1)
                    },
                    modifier = Modifier.size(76.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("+", fontSize = 30.sp)
                }

                Spacer(Modifier.weight(1f))

                FilterChip(
                    selected = isAcOn,
                    onClick = onToggleAc,
                    label = {
                        Text(
                            text = if (isAcOn) {
                                "AC ON"
                            } else {
                                "AC OFF"
                            }
                        )
                    },
                    modifier = Modifier
                        .heightIn(min = 76.dp)
                )
            }

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Text("Fan")

                Slider(
                    value = fanSpeed.toFloat(),
                    onValueChange = {
                        onFanSpeedChange(
                            it.roundToInt()
                        )
                    },
                    valueRange = 0f..7f,
                    steps = 6,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp)
                )

                Text("$fanSpeed/7")
            }
        }
    }
}

@Composable
fun CompactNavigation(
    selected: HomeDestination,
    onSelected: (HomeDestination) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surface
            )
            .horizontalScroll(
                rememberScrollState()
            )
            .padding(8.dp),

        horizontalArrangement =
            Arrangement.spacedBy(8.dp)
    ) {

        HomeDestination.entries.forEach { item ->

            FilterChip(
                selected = selected == item,

                onClick = {
                    onSelected(item)
                },

                label = {
                    Text(item.title)
                },

                modifier = Modifier
                    .heightIn(min = 76.dp)
            )
        }
    }
}

@Composable
fun AutomotiveNavigation(
    selected: HomeDestination,
    onSelected: (HomeDestination) -> Unit
) {

    Column(
        modifier = Modifier
            .width(120.dp)
            .fillMaxHeight()
            .background(
                MaterialTheme.colorScheme.surface
            )
            .padding(8.dp),

        verticalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {
        HomeDestination.entries.forEach { item ->
            val isSelected = selected == item
            Surface(
                onClick = {
                    onSelected(item)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 76.dp),
                shape = RoundedCornerShape(16.dp),
                color = if (isSelected) {
                    MaterialTheme
                        .colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surface
                },
                contentColor = if (isSelected) {
                    MaterialTheme
                        .colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            ) {
                Box(
                    modifier = Modifier.padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
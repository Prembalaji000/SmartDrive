package com.example.smartdrive

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.smartdrive.compose.VehicleRouter
import com.example.smartdrive.ui.theme.SmartDriveTheme

class MainActivity : ComponentActivity() {

    private val viewModel : VehicleViewModel by viewModels()

    private val speedPermission = "android.car.permission.CAR_SPEED"

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                viewModel.readVehicleSpeed()
            } else {
                android.widget.Toast.makeText(
                    this,
                    "Vehicle speed permission denied",
                    android.widget.Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val uiState by viewModel.uiState.collectAsState()

            SmartDriveTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    VehicleRouter(
                        viewModel = viewModel
                    )
                    /*VehicleDashboardScreen(
                        uiState = uiState,
                        onReadSpeed = {
                            requestVehicleSpeed()
                        }
                    )*/
                }
            }
        }
    }

    private fun requestVehicleSpeed() {
        if (
            checkSelfPermission(speedPermission) ==
            PackageManager.PERMISSION_GRANTED
        ) {
            viewModel.readVehicleSpeed()
        } else {
            permissionLauncher.launch(
                speedPermission
            )
        }
    }
}

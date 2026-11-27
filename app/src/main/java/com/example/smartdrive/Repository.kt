package com.example.smartdrive

import android.car.Car
import android.car.VehiclePropertyIds
import android.car.hardware.property.CarPropertyManager
import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Repository(
    private val context: Context
) {


    suspend fun getVehicleSpeed(): Float = withContext(Dispatchers.IO){
        val car = Car.createCar(context) ?: error("CarService unavailable")

        try {
            val propertyManager = car.getCarManager(
                Car.PROPERTY_SERVICE
            ) as? CarPropertyManager ?: error("Property service unavailable")
            val speedMs = propertyManager.getFloatProperty(
                VehiclePropertyIds.PERF_VEHICLE_SPEED,
                0
            )
            speedMs * 3.6f
        } finally {
            car.disconnect()
        }

    }

}
package com.example.autolife.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autolife.data.CarDao
import com.example.autolife.data.MaintenanceDao
import com.example.autolife.model.Car
import com.example.autolife.model.Maintenance
import kotlinx.coroutines.launch

/**
 * ViewModel encargado de toda la lógica de Vehículos (Car) y Mantenimientos (Maintenance).
 * Recibe ambos DAOs (CarDao y MaintenanceDao) a través de la inyección de dependencia
 * proporcionada por CarViewModelFactory.
 */
class CarViewModel(
    val carDao: CarDao,
    private val maintenanceDao: MaintenanceDao
) : ViewModel() {

    // ➡️ DATOS EXPUESTOS A LA UI

    /**
     * Obtiene y expone el Flow de todos los vehículos registrados.
     * Usado en CarListScreen.
     */
    val allCars = carDao.getAllCars()

    /**
     * Función para obtener el Flow de un vehículo específico por su ID.
     * Usado en CarDetailScreen.
     */
    fun getCarById(carId: Int) = carDao.getCar(carId)

    /**
     * Función para obtener el Flow del historial de mantenimiento de un vehículo.
     * Usado en CarDetailScreen.
     */
    fun getMaintenancesByCarId(carId: Int) = maintenanceDao.getMaintenancesForCar(carId)

    // ➡️ FUNCIONES DE NEGOCIO (Guardado de datos)

    /**
     * Guarda un nuevo vehículo o actualiza uno existente.
     * Llamado desde RegisterCarScreen.
     */
    fun saveCar(
        make: String,
        model: String,
        plate: String,
        year: String,
        mileage: String,
        photoUri: String?
    ) = viewModelScope.launch {
        // Mapeo de String de la UI a los tipos de datos de Room
        val newCar = Car(
            make = make,
            model = model,
            plate = plate,
            year = year.toIntOrNull() ?: 0, // Convierte a Int, usa 0 si falla
            currentMileage = mileage.toIntOrNull() ?: 0, // Convierte a Int, usa 0 si falla
            photoUri = photoUri // URI del recurso nativo (Cámara/Galería)
        )
        carDao.insertCar(newCar)
    }

    /**
     * Guarda un nuevo registro de mantenimiento.
     * Llamado desde RegisterMaintenanceScreen.
     */
    fun saveMaintenance(
        carId: Int,
        type: String,
        date: Long,
        mileage: Int,
        cost: Double,
        location: String?
    ) = viewModelScope.launch {
        val newMaintenance = Maintenance(
            carId = carId,
            type = type,
            date = date,
            mileage = mileage,
            cost = cost,
            location = location // Coordenadas del recurso nativo (GPS)
        )
        maintenanceDao.insertMaintenance(newMaintenance)
    }
}
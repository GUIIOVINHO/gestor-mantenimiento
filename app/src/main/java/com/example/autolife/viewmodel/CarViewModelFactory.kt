package com.example.autolife.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.autolife.data.CarDao
import com.example.autolife.data.MaintenanceDao

/**
 * Factory personalizada para crear el CarViewModel.
 * Es responsable de inyectar las dependencias (CarDao y MaintenanceDao)
 * en el constructor del CarViewModel.
 */
@Suppress("UNCHECKED_CAST")
class CarViewModelFactory(
    private val carDao: CarDao,
    private val maintenanceDao: MaintenanceDao
) : ViewModelProvider.Factory {

    /**
     * @param modelClass La clase del ViewModel que el sistema de Android quiere crear.
     * @return T La instancia del ViewModel.
     */
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Verifica que la clase solicitada sea CarViewModel
        if (modelClass.isAssignableFrom(CarViewModel::class.java)) {
            // Si lo es, crea una nueva instancia inyectándole ambos DAOs
            return CarViewModel(carDao, maintenanceDao) as T
        }
        // Si se solicita una clase diferente, lanza una excepción
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

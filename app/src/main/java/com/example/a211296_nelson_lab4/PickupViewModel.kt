package com.example.a211296_nelson_lab4

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.a211296_nelson_lab4.data.PickupData

class PickupViewModel : ViewModel() {

    var pickupList = mutableStateListOf<PickupData>()
        private set

    fun addPickup(pickup: PickupData) {
        pickupList.add(pickup)
    }
}
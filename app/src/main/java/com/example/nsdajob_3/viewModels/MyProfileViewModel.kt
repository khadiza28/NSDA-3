package com.example.nsdajob_3.viewModels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.nsdajob_3.repo.UserRepository

class MyProfileViewModel(private val repo: UserRepository) : ViewModel() {

    val usernameUpdateResult = MutableLiveData<Boolean>()

    fun updateUsername(userId: String, username: String) {
        repo.updateUsername(userId, username) { success ->
            usernameUpdateResult.value = success
        }
    }

    fun shareLocation(userId: String, lat: Double, lng: Double) {
        repo.updateLocation(userId, lat, lng)
    }
}
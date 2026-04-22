package com.example.a211296_nelson_lab4

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.a211296_nelson_lab4.data.User

class UserViewModel : ViewModel() {

    var user by mutableStateOf<User?>(null)
        private set

    fun login(newUser: User) {
        user = newUser
    }
}
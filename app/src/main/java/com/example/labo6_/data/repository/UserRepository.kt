package com.example.labo6_.data.repository

import com.example.labo6_.data.model.User

interface UserRepository {
    suspend fun getUsers(): Result<List<User>>
}
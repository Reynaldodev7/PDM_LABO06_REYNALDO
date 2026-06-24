package com.example.labo6_.data.repository

import com.example.labo6_.data.api.KtorClient
import com.example.labo6_.data.api.users.UserDto
import com.example.labo6_.data.api.users.toModel
import com.example.labo6_.data.model.User
import io.ktor.client.call.body
import io.ktor.client.request.get

class UserRepositoryImpl : UserRepository {

    override suspend fun getUsers(): Result<List<User>> {
        return try {
            val users = KtorClient.client
                .get("https://www.themealdb.com/api/json/v1/1/search.php?s=")
                .body<List<UserDto>>()
                .map { it.toModel() }
            Result.success(users)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
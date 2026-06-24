package com.example.labo6_.data.api.receta

import com.example.labo6_.data.model.User
import kotlinx.serialization.Serializable
import kotlin.Int

@Serializable
data class RecetaDto(
    val idMeal: Int,
    val strMeal: String,
    val strCategory: String,
    val strArea: String,
    val strMealThumb: String
)

fun RecetaDto.toModel(): User {
    return Receta(
        idMeal = idMeal,
        strMeal = strMeal,
        strCategory = strCategory,
        strArea = strArea,
        strMealThumb = strMealThumb
    )
}
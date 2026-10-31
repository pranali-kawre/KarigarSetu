package com.example.karigarsetu.util

import kotlinx.coroutines.flow.Flow

//It has 3 states - loading , success , error

//fun loadToFigureOutFromServer(): Flow<Results>{
//
//}
sealed class Results {
    object loading: Results()

    data class success(val ToFigureOut: String): Results()

    data class Error(val t:Throwable) : Results()

}
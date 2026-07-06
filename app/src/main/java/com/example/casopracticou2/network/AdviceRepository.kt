package com.example.casopracticou2.network

class AdviceRepository {

    suspend fun getAdvice(): String {

        return try {

            RetrofitInstance.api
                .getAdvice()
                .slip
                .advice

        } catch (e: Exception) {

            "No fue posible obtener un consejo."

        }

    }

}
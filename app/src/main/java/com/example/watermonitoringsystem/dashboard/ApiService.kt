package com.example.watermonitoringsystem.dashboard

import com.example.watermonitoringsystem.datamodel.DiseaseResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    // Fetch list of diseases/symptoms
    @GET("api/diseases")
    suspend fun getDiseases(): DiseaseResponse

    // Submit selected symptoms
    @POST("api/cases")
    suspend fun submitCase(@Body caseData: Map<String, @JvmSuppressWildcards Any>): CaseResponse
}

data class CaseResponse(
    val message: String,
    val report_id: String
)

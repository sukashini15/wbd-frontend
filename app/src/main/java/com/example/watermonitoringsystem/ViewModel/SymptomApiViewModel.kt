package com.example.watermonitoringsystem.ViewModel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.watermonitoringsystem.dashboard.CaseResponse
import com.example.watermonitoringsystem.dashboard.RetrofitInstance
import com.example.watermonitoringsystem.datamodel.DiseaseResponse
import com.example.watermonitoringsystem.datamodel.Symptom
import kotlinx.coroutines.launch

class SymptomApiViewModel : ViewModel() {

    var symptoms by mutableStateOf<List<Symptom>>(emptyList())
        private set
    var isLoading by mutableStateOf(true)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    var reportId: String? = null // store report_id for updates

    init {
        fetchSymptoms()
    }

    fun fetchSymptoms() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response: DiseaseResponse = RetrofitInstance.api.getDiseases()
                symptoms = response.diseases.mapIndexed { index, name ->
                    Symptom(id = index, name = name, isSelected = false)
                }
                error = null
            } catch (e: Exception) {
                error = e.localizedMessage ?: "Failed to fetch symptoms"
            } finally {
                isLoading = false
            }
        }
    }

    fun toggleSymptomSelection(symptomId: Int) {
        symptoms = symptoms.map { symptom ->
            if (symptom.id == symptomId) symptom.copy(isSelected = !symptom.isSelected)
            else symptom
        }
    }

    fun submitSymptoms(userId: String, age: Int, duration: Int, onResult: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val selectedSymptoms = symptoms.filter { it.isSelected }.map { it.name }
                val payload = mutableMapOf<String, Any>(
                    "user_id" to userId,
                    "symptoms" to selectedSymptoms,
                    "age" to age,
                    "duration" to duration
                )
                reportId?.let { payload["report_id"] = it }

                val response: CaseResponse = RetrofitInstance.api.submitCase(payload)
                reportId = response.report_id
                onResult(response.message)
            } catch (e: Exception) {
                onResult("Failed: ${e.message}")
            }
        }
    }
}

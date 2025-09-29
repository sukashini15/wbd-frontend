//package com.example.watermonitoringsystem.ViewModel
//
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.watermonitoringsystem.dashboard.RetrofitInstance
//import kotlinx.coroutines.launch
//
//class WaterReportViewModel : ViewModel() {
//    var isLoading = false
//    var error: String? = null
//
//    fun submitWaterReport(
//        userId: String,
//        ph: Double?,
//        turbidity: Double?,
//        temperature: Double?,
//        rainfall: Double?,
//        reportId: String?,  // pass the reportId from SymptomApiViewModel
//        onResult: (String) -> Unit
//    ) {
//        viewModelScope.launch {
//            isLoading = true
//            try {
//                val payload = mutableMapOf<String, Any>(
//                    "user_id" to userId
//                )
//                reportId?.let { payload["report_id"] = it }
//                ph?.let { payload["ph"] = it }
//                turbidity?.let { payload["turbidity"] = it }
//                temperature?.let { payload["temperature"] = it }
//                rainfall?.let { payload["rainfall"] = it }
//
//                val response = RetrofitInstance.api.submitCase(payload)
//
//                onResult(response.message)
//            } catch (e: Exception) {
//                onResult(e.localizedMessage ?: "Failed to submit water report")
//            } finally {
//                isLoading = false
//            }
//        }
//    }
//}

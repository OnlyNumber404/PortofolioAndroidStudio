package com.example.portofolio

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

data class ProfileData(
    val name: String = "",
    val role: String = "",
    val professionalSummary: String = "",
    val contact: String = "",
    val work: String = "",
    val location: String = ""
)
suspend fun fetchProfile(
    fallback: ProfileData = ProfileData()
): ProfileData {
    return try {
        val snapshot = Firebase.firestore
            .collection("profile")
            .document("IEX4huY14Xkusj7VBitr")
            .get()
            .await()

//        Untuk Pengecekan apakah data ada atau tidak
        Log.d("PortofolioRepo", "exists=${snapshot.exists()}, data=${snapshot.data}")

        if (snapshot.exists()) {
            fallback.copy(
                name = snapshot.getString("name") ?: fallback.name,
                role = snapshot.getString("role") ?: fallback.role,
                professionalSummary = snapshot.getString("professionalSummary") ?: fallback.professionalSummary,
                contact = snapshot.getString("contact") ?: fallback.contact,
                work = snapshot.getString("work") ?: fallback.work,
                location = snapshot.getString("location") ?: fallback.location
            )
        } else {
            fallback
        }
    } catch (e: Exception) {
        Log.e("Portofolio Repository", "Gagal Mengambil data", e)
        fallback
    }
}
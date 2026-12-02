package com.example.portofolio

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

data class ProfileData(
    val name: String = "Nama",
    val role: String = "Role",
    val professionalSummary: String = "PorfessionalSummary",
    val contact: List<Map<String, String>> = emptyList(),
    val work: List<String> = listOf(
        "https://github.com/OnlyNumber404",
        "https://github.com/OnlyNumber404",
        "https://github.com/OnlyNumber404",
        "https://github.com/OnlyNumber404",
        "https://github.com/OnlyNumber404",
        "https://github.com/OnlyNumber404",
        "https://github.com/OnlyNumber404"
    ),
    val location: List<String> = listOf("City / Region", "Base / Office", "Available Worldwide")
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
                contact = (snapshot.get("contact") as? List<*>)?.mapNotNull { it as? Map<String, String> } ?: fallback.contact,
                work = snapshot.get("work") as? List<String> ?: fallback.work,
                location = snapshot.get("location") as? List<String> ?: fallback.location
            )
        } else {
            fallback
        }
    } catch (e: Exception) {
        Log.e("Portofolio Repository", "Gagal Mengambil data", e)
        fallback
    }
}

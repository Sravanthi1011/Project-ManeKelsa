package com.example.manekelsa

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions

/**
 * Firebase-ready helper for the student success criteria:
 * availability updates should sync instantly to all users.
 *
 * After adding google-services.json and enabling the google-services plugin,
 * call updateAvailability(workerPhone, true/false) from the switch.
 */
class AvailabilityRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    fun updateAvailability(workerPhone: String, available: Boolean) {
        firestore.collection("workers")
            .document(workerPhone)
            .set(mapOf("available" to available), SetOptions.merge())
    }

    fun listenAvailability(onChanged: (workerPhone: String, available: Boolean) -> Unit) {
        firestore.collection("workers").addSnapshotListener { snapshot, _ ->
            snapshot?.documents?.forEach { document ->
                val available = document.getBoolean("available") ?: return@forEach
                onChanged(document.id, available)
            }
        }
    }
}

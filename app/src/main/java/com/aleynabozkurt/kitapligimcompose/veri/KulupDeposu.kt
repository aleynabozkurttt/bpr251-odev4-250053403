package com.aleynabozkurt.kitapligimcompose.veri

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class KulupDeposu {
    private val db = FirebaseFirestore.getInstance()
    private val incelemeler = db.collection("incelemeler")

    fun akisiIzle() = callbackFlow {
        val dinleyici = incelemeler
            .orderBy("olusturmaZamani", Query.Direction.DESCENDING)
            .addSnapshotListener { sonuc, hata ->
                if (hata != null) close(hata)
                else trySend(
                    sonuc?.toObjects(Inceleme::class.java) ?: emptyList()
                )
            }
        awaitClose { dinleyici.remove() }
    }

    suspend fun ekle(inceleme: Inceleme) {
        incelemeler.add(inceleme).await()
    }

    suspend fun sil(id: String) {
        incelemeler.document(id).delete().await()
    }
}

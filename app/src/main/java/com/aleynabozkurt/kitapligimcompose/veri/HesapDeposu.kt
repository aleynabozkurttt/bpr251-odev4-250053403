package com.aleynabozkurt.kitapligimcompose.veri

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class HesapDeposu {
    val auth = FirebaseAuth.getInstance()

    suspend fun giris(email: String, sifre: String) {
        auth.signInWithEmailAndPassword(email, sifre).await()
    }

    suspend fun kayit(email: String, sifre: String) {
        auth.createUserWithEmailAndPassword(email, sifre).await()
    }

    fun cikis() {
        auth.signOut()
    }
}

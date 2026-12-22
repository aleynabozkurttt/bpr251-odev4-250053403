package com.aleynabozkurt.kitapligimcompose.veri

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.*

@Keep
data class Inceleme(
    @DocumentId val id: String = "",
    val sahipId: String = "",
    val kitapAdi: String = "",
    val puan: Int = 1,
    val yorum: String = "",
    @ServerTimestamp val olusturmaZamani: Timestamp? = null
)

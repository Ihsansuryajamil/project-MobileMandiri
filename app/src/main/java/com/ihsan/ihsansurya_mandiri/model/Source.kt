package com.ihsan.ihsansurya_mandiri.model

import android.os.Parcelable // <-- TAMBAHKAN IMPORT INI
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize // <-- TAMBAHKAN IMPORT INI

@Parcelize // <-- TAMBAHKAN ANOTASI INI
data class Source(
    @SerializedName("id")
    val id: String?,
    @SerializedName("name")
    val name: String
) : Parcelable // <-- TAMBAHKAN IMPLEMENTASI INI
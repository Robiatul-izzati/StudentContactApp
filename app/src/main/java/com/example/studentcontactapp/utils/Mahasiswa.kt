package com.example.studentcontactapp.utils

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Mahasiswa(
    val id: Int? = null,
    val nama: String,
    val nim: String,
    val email: String,
    val semester: String,
    val prodi: String
) : Parcelable
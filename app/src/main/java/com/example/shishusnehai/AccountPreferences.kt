package com.example.shishusnehai

import android.content.Context
import android.content.SharedPreferences
import com.google.firebase.auth.FirebaseAuth

/**
 * Keeps each caregiver's locally stored app data in a separate preference file.
 * Data remains on this device; Firebase Authentication supplies the account UID.
 */
object AccountPreferences {
    fun current(context: Context, dataset: String): SharedPreferences? {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return null
        return context.getSharedPreferences("${dataset}_${uid}", Context.MODE_PRIVATE)
    }
}
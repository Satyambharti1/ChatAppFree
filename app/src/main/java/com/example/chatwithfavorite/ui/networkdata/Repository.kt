package com.example.chatwithfavorite.ui.networkdata

import android.util.Log
import com.example.chatwithfavorite.ui.model.User
import com.example.chatwithfavorite.utils.LoadingDialogue
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class Repository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun registerUser(
        name: String,
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        // Step 1: Check if email already exists
        auth.fetchSignInMethodsForEmail(email)
            .addOnCompleteListener { fetchTask ->
                if (fetchTask.isSuccessful) {
                    val signInMethods = fetchTask.result?.signInMethods
                    if (!signInMethods.isNullOrEmpty()) {
                        onResult(false, "Email already exists. Please login instead.")
                        return@addOnCompleteListener
                    }


                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val uid = auth.currentUser?.uid ?: ""

                                val user = User(
                                    uid = uid,
                                    name = name,
                                    email = email,
                                    points = "0",
                                    createdAt = System.currentTimeMillis()
                                )

                                db.collection("users")
                                    .document(uid)
                                    .set(user)
                                    .addOnSuccessListener {
                                        onResult(true, null)
                                    }
                                    .addOnFailureListener { e ->
                                        onResult(false, e.message)
                                    }

                            } else {
                                onResult(false, task.exception?.message)
                            }
                        }

                } else {
                    onResult(false, fetchTask.exception?.message)
                }
            }
    }



    fun loginUser(
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        // Step 1: Check if email is registered
        auth.fetchSignInMethodsForEmail(email)
            .addOnCompleteListener { fetchTask ->
                if (fetchTask.isSuccessful) {
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                onResult(true, null)  // ✅ Login successful
                            } else {
                                // Email exists but password is wrong
                                onResult(false, "Incorrect password. Please try again.")
                            }
                        }

                } else {
                    onResult(false, fetchTask.exception?.message)
                }
            }
    }


    fun getCurrentUserData(callback: (User?) -> Unit) {
        val currentUser = auth.currentUser
        val uid = currentUser?.uid

        if (uid == null) {
            Log.d("UserData", "No user is currently logged in")
            callback(null)
            return
        }

        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val user = User(
                        name = document.getString("name") ?: "N/A",
                        email = document.getString("email") ?: "N/A",
                        points = document.getString("points") ?: "N/A",
                        createdAt = document.getLong("createdAt") ?: 0L
                    )
                    callback(user)
                } else {
                    Log.d("UserData", "User document does not exist")
                    callback(null)
                }
            }
            .addOnFailureListener {
                callback(null)
            }
    }
}

package com.example.niqui.data.repository

import com.example.niqui.core.firebase.FirebaseProvider
import com.example.niqui.data.model.User

class UserRepository {

    private val auth = FirebaseProvider.auth
    private val firestore = FirebaseProvider.firestore

    fun registerUser(
        nombre: String,
        correo: String,
        contrasena: String,
        onComplete: (Boolean, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(correo, contrasena)
            .addOnSuccessListener { resultado ->

                val uid = resultado.user?.uid

                if (uid == null) {
                    onComplete(false, "Usuario no encontrado")
                    return@addOnSuccessListener
                }

                val usuario = User(
                    id = uid,
                    nombre = nombre,
                    correo = correo
                )

                firestore.collection("users")
                    .document(uid)
                    .set(usuario)
                    .addOnSuccessListener {
                        onComplete(true, null)
                    }
                    .addOnFailureListener { error ->
                        onComplete(false, error.message)
                    }
            }
            .addOnFailureListener { error ->
                onComplete(false, error.message)
            }
    }

    fun loginUser(
        correo: String,
        contrasena: String,
        onComplete: (Boolean, String?) -> Unit
    ) {
        auth.signInWithEmailAndPassword(correo, contrasena)
            .addOnSuccessListener {
                onComplete(true, null)
            }
            .addOnFailureListener { error ->
                onComplete(false, error.message)
            }
    }

    fun getCurrentUser(
        onComplete: (User?, String?) -> Unit
    ) {
        val uid = auth.currentUser?.uid

        if (uid == null) {
            onComplete(null, "No hay una sesión activa")
            return
        }

        firestore.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {
                    val user = document.toObject(User::class.java)
                    onComplete(user, null)
                } else {
                    onComplete(null, "Usuario no encontrado")
                }
            }
            .addOnFailureListener { error ->
                onComplete(null, error.message)
            }
    }

    fun logoutUser() {
        auth.signOut()
    }
}

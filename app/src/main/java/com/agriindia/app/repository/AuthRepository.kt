package com.agriindia.app.repository

import android.content.Context
import com.agriindia.app.data.AppDatabase
import com.agriindia.app.data.UserEntity
import com.agriindia.app.model.User
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

class AuthRepository(context: Context) {

    private val auth: FirebaseAuth = Firebase.auth
    private val firestore: FirebaseFirestore = Firebase.firestore
    private val userDao = AppDatabase.getDatabase(context).userDao()

    suspend fun getCurrentUser(): User? {
        val firebaseUser = auth.currentUser ?: return null
        return fetchOrCreateProfile(
            uid = firebaseUser.uid,
            fallbackName = firebaseUser.displayName.orEmpty(),
            fallbackEmail = firebaseUser.email.orEmpty(),
            fallbackPhone = firebaseUser.phoneNumber.orEmpty()
        )
    }

    suspend fun signIn(email: String, password: String): Result<User> {
        return try {
            // Keeps your existing "admin" shortcut compatible with Firebase Email Auth
            val normalizedEmail = if (email.equals("admin", ignoreCase = true)) {
                "admin@agriindia.com"
            } else {
                email.trim()
            }

            val authResult = auth
                .signInWithEmailAndPassword(normalizedEmail, password)
                .await()

            val firebaseUser = authResult.user
                ?: return Result.failure(Exception("Unable to load authenticated user."))

            val user = fetchOrCreateProfile(
                uid = firebaseUser.uid,
                fallbackName = firebaseUser.displayName.orEmpty(),
                fallbackEmail = firebaseUser.email ?: normalizedEmail,
                fallbackPhone = firebaseUser.phoneNumber.orEmpty()
            )

            cacheUserLocally(user)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signUp(
        name: String,
        email: String,
        phone: String,
        state: String,
        password: String
    ): Result<User> {
        return try {
            val cleanName = name.trim()
            val cleanEmail = email.trim()
            val cleanPhone = phone.trim()
            val cleanState = state.trim()

            val authResult = auth
                .createUserWithEmailAndPassword(cleanEmail, password)
                .await()

            val firebaseUser = authResult.user
                ?: return Result.failure(Exception("Account creation failed."))

            // Sync display name into Firebase Auth profile
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(cleanName)
                .build()
            firebaseUser.updateProfile(profileUpdates).await()

            val user = User(
                uid = firebaseUser.uid,
                name = cleanName,
                email = cleanEmail,
                phone = cleanPhone,
                state = cleanState,
                profileImageUrl = null
            )

            // Save full farmer profile in Cloud Firestore under users/{uid}
            firestore.collection("users")
                .document(user.uid)
                .set(user)
                .await()

            cacheUserLocally(user)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email.trim()).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut() {
        auth.signOut()
    }

    private suspend fun fetchOrCreateProfile(
        uid: String,
        fallbackName: String,
        fallbackEmail: String,
        fallbackPhone: String
    ): User {
        return try {
            val snapshot = firestore.collection("users")
                .document(uid)
                .get()
                .await()

            snapshot.toObject(User::class.java) ?: User(
                uid = uid,
                name = fallbackName,
                email = fallbackEmail,
                phone = fallbackPhone,
                state = "",
                profileImageUrl = null
            )
        } catch (_: Exception) {
            // Offline fallback when Firestore cache has not synced yet
            User(
                uid = uid,
                name = fallbackName,
                email = fallbackEmail,
                phone = fallbackPhone,
                state = "",
                profileImageUrl = null
            )
        }
    }

    private suspend fun cacheUserLocally(user: User) {
        try {
            // Never store raw passwords in Room; Firebase Auth handles credentials
            userDao.insertUser(
                UserEntity(
                    uid = user.uid,
                    email = user.email,
                    passwordHash = "",
                    name = user.name,
                    phone = user.phone,
                    state = user.state,
                    profileImageUrl = user.profileImageUrl
                )
            )
        } catch (_: Exception) {
            // Ignore local cache write failures so cloud login still succeeds
        }
    }
}

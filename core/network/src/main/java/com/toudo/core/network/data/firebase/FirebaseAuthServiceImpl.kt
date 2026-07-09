package com.toudo.core.network.data.firebase

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser
import com.toudo.core.network.data.firebase.IFirebaseAuthService
import com.toudo.core.network.data.firebase.toBaseUser
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import javax.inject.Singleton

@Singleton
class FirebaseAuthServiceImpl: com.toudo.core.network.data.firebase.IFirebaseAuthService {

    private var TAG = this.javaClass.name
    private var auth: FirebaseAuth = FirebaseAuth.getInstance()

    override suspend fun loginFirebaseUser(
        email: String,
        password: String
    ): DataResult<BaseUser> =
        withContext(Dispatchers.IO) {
            try {
                // .await() suspends the coroutine until the task finishes
                val result = auth.signInWithEmailAndPassword(email, password).await()
                val firebaseUser = result.user

                if (firebaseUser != null) {
                    Log.d(TAG, "loginWithFirebaseAuthCredentials():: Success")
                    DataResult.Success(firebaseUser.toBaseUser())
                } else {
                    // Scenario: Success signal but null user
                    DataResult.Error<BaseUser>(
                        exception = NullPointerException(),
                        message = "loginWithFirebaseAuthCredentials():: Success signal received, but no user object found"
                    )
                }
            } catch (e: Exception) {
                // .await() throws exceptions directly into the catch block if the task fails
                val (mappedException, errorMessage) = handleAuthError(e)
                Log.e(TAG, "loginWithFirebaseAuthCredentials():: try-catch(): Error: $errorMessage", e)

                DataResult.Error<BaseUser>(
                    exception = mappedException,
                    message = "loginWithFirebaseAuthCredentials():: try-catch(): $errorMessage"
                )
            }
        }

    override suspend fun createNewFirebaseUser(
        email: String,
        password: String
    ): DataResult<BaseUser> =
        withContext(Dispatchers.IO) {
            try {
                // .await() suspends the coroutine until the task finishes
                val result = auth.createUserWithEmailAndPassword(email, password).await()
                val firebaseUser = result.user

                if (firebaseUser != null) {
                    Log.d(TAG, "createNewFirebaseUserAuthCredentials():: Success")
                    DataResult.Success(firebaseUser.toBaseUser())
                } else {
                    // Scenario: Success signal but null user
                    DataResult.Error<FirebaseUser>(
                        exception = NullPointerException(),
                        message = "createNewFirebaseUserAuthCredentials():: Success signal received, but no user object found"
                    )
                }
            } catch (e: Exception) {
                // .await() throws exceptions directly into the catch block if the task fails
                val (mappedException, errorMessage) = handleAuthError(e)
                Log.e(TAG, "createNewFirebaseUserAuthCredentials():: try-catch(): Error: $errorMessage", e)

                DataResult.Error<FirebaseUser>(
                    exception = mappedException,
                    message = "createNewFirebaseUserAuthCredentials():: try-catch(): $errorMessage"
                )
            }
        }

    private fun handleAuthError(e: Exception): Pair<Exception, String> {
        return when (e) {
            // --- CreateUser Specific ---
            is FirebaseAuthUserCollisionException -> {
                Pair(e, "An account already exists with this email.")
            }
            is FirebaseAuthWeakPasswordException -> {
                // You can get the specific reason if needed
                Pair(e, ("Password is too weak: ${e.reason}"))
            }
            // --- SignIn Specific ---
            is FirebaseAuthInvalidUserException -> {
                // This happens if the user was deleted or disabled
                Pair(e, "No user found or account disabled.")
            }
            is FirebaseAuthInvalidCredentialsException -> {
                // In SignIn, this usually means 'Wrong Password'
                Pair(e, "Invalid login credentials.")
            }
            else -> {
                Pair(e, "Error: ${e.localizedMessage}")
            }
        }
    }

}
package com.example.animetest.auth.domain

import com.example.animetest.auth.data.UserDao
import com.example.animetest.auth.data.UserEntity

class UserRepository(
    private val userDao: UserDao,
    private val sessionManager: SessionManager
) {

    suspend fun register(email: String, password: String): Result<Long> {
        return try {
            val existing = userDao.getByEmail(email)
            if (existing != null) {
                return Result.failure(IllegalStateException("Пользователь уже существует"))
            }
            val salt = PasswordHasher.generateSalt()
            val hash = PasswordHasher.hash(password, salt)
            val id = userDao.insert(
                UserEntity(
                    email = email,
                    passwordHash = hash,
                    salt = salt
                )
            )
            sessionManager.setLoggedInUserId(id)
            Result.success(id)
        } catch (t: Throwable) {
            Result.failure(IllegalStateException("Не удалось создать аккаунт: ${t.message}"))
        }
    }

    suspend fun authorize(email: String, password: String): Result<UserEntity> {
        val existing = userDao.getByEmail(email)
        return if (existing != null &&
            PasswordHasher.verify(password, existing.salt, existing.passwordHash)
        ) {
            sessionManager.setLoggedInUserId(existing.id)
            Result.success(existing)
        } else {
            Result.failure(IllegalArgumentException("Неверные данные"))
        }
    }

    fun getCurrentUserId(): Long? = sessionManager.getLoggedInUserId()
    fun logout() = sessionManager.clear()

    suspend fun getCurrentUserEmail(): String? {
        val id = getCurrentUserId() ?: return null
        return userDao.getById(id)?.email
    }
}



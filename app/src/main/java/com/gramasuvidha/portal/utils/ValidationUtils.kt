package com.gramasuvidha.portal.utils

object ValidationUtils {
    fun isValidRating(rating: Int): Boolean = rating in 1..5
    fun isValidComment(comment: String): Boolean = comment.trim().length >= 3
}

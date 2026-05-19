package com.gramasuvidha.portal.utils

import android.text.format.DateFormat

fun Long.toDisplayDate(): String {
    return DateFormat.format("dd MMM yyyy", this).toString()
}

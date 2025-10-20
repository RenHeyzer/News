package com.example.news.common.extensions

import android.content.Context
import android.widget.ImageView
import android.widget.Toast
import coil.load
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun ImageView.loadImage(img: String?) {
    load(img) {
        crossfade(true)
        crossfade(1000)
    }
}

fun Context.toast(mass: String) {
    Toast.makeText(this, mass, Toast.LENGTH_LONG).show()
}

fun dateFormatter(oldStringDate: String?): String? {
    if (oldStringDate == null || oldStringDate == "")
        return ""
    val newDate: String?
    val dateFormat = SimpleDateFormat("E, d MMM yyyy", Locale.ENGLISH)
    newDate = try {
        val date: Date = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'").parse(oldStringDate)
        dateFormat.format(date)
    } catch (e: ParseException) {
        e.printStackTrace()
        oldStringDate
    }
    return newDate
}



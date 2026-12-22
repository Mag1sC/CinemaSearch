package com.kazbekov.cinemasearch.util

object Logger {

    var tag = "LOG"
    var tagDivider = ":"

    fun debug(text: String) {
        println(tag + tagDivider + "DEBUG " + text)
    }
}
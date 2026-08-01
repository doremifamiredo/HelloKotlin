package ru.netology

import kotlin.random.Random

fun main() {
    val likes = Random.nextInt(100).toString()
    val lastSymbol = likes.elementAt(likes.length - 1) === '1'
    val preLastSymbol = if (likes.length > 1) likes.elementAt(likes.length - 2) === '1' else false
    val people =
        when {
            preLastSymbol -> "людям"
            lastSymbol -> "человеку"
            else -> "людям"
        }
    val text = "Понравилось $likes $people"
    println(text)
}
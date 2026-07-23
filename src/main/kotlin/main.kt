package ru.netology

fun main() {
    var likes = 111.toString()
    val lastSymbol = likes.elementAt(likes.length - 1) === '1'
    val preLastSymbol = if (likes.length > 1) likes.elementAt(likes.length - 2) === '1' else false
    val people =
        when {
            preLastSymbol -> "людям"
            lastSymbol -> "человеку"
            else -> "людям"
        }
    val text = "Понравилось " + likes + ' ' + people
    println(text)
}
package ru.netology

import kotlin.math.round

fun main() {
    var amount = 10000
    var isRegular = true
    val discountStart = 1_000
    val discountFix = 100
    val percentStart = 10_000
    val discountPercent = 0.05
    val loyaltyPercent = 0.01
    var result:Double
    if (amount > discountStart) {
        if (amount > percentStart) {
            result = amount * (1 - discountPercent)
        } else {
            result = (amount - discountFix).toDouble()
        }
    } else result = amount.toDouble()
    if (isRegular) {
        result *= 1 - loyaltyPercent
    }
    println(round(result))
}
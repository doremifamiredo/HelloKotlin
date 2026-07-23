package ru.netology

import kotlin.math.round

fun main() {
    val amount = 15_000
    val isRegular = true
    val discountStart = 1_000
    val discountFix = 100
    val percentStart = 10_000
    val discountPercent = 0.05
    val loyaltyPercent = 0.01
    var result =
        when {
            amount > percentStart -> amount * (1 - discountPercent)
            amount > discountStart -> amount - discountFix
            else -> amount
        } as Double
    if (isRegular) {
        result *= 1 - loyaltyPercent
    }
    println(round(result))
}
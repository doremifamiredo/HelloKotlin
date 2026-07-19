package ru.netology

fun main() {
    val commissionPercent = 0.75
    val minCommission = 35
    val amount = 10000

    val totalCommission = amount / 100 * commissionPercent
    val result = if (totalCommission > minCommission) totalCommission else minCommission
    println(result)
}
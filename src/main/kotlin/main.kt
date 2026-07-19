package ru.netology

fun main() {
    val commissionPercent = 0.75
    val minCommission = 35
    var amount = 10000

    var totalCommission = amount / 100 * commissionPercent
    var result = if (totalCommission > minCommission) totalCommission else minCommission
    println(result)
}

package ru.netology

import kotlin.math.roundToInt
import kotlin.random.Random

const val visaPercent = 0.75
const val visaMinComm = 35
const val masterPercent = 0.6
const val masterFree = 75_000
const val masterFix = 20
const val dailyLimit = 150_000
const val monthlyLimit = 600_000

fun main() {
    val amount = Random.nextInt(150_000)
    val amountMonth = Random.nextInt(600_000)
    val typeCard = getTypeCard()

    val checkDailyLimit = amount <= dailyLimit
    val checkMonthlyLimit = if (checkDailyLimit) (amountMonth + amount) < monthlyLimit else false
    val result = if (checkMonthlyLimit) {
        "комиссия составит " + getCommission(amount, amountMonth, typeCard)
    } else "превышен лимит"

    println("Для перевода по карте $typeCard на сумму $amount (за месяц $amountMonth) $result")
}

fun getCommission(amount: Int, amountMonth: Int = 0, typeCard: String = "Мир") = when (typeCard) {
    "Mastercard" -> {
        val sum = if (amountMonth + amount > masterFree) getMasterSum(amount, amountMonth) else return 0
        ((sum * masterPercent).roundToInt() / 100) + masterFix
    }

    "Visa" -> {
        val com = (amount * visaPercent).roundToInt() / 100
        if (com < visaMinComm) visaMinComm else com
    }

    else -> 0
}

fun getMasterSum(amount: Int, amountMonth: Int): Int = when {
    (amountMonth > masterFree) -> amount
    else -> amountMonth + amount - masterFree
}


fun getTypeCard(): String = when (Random.nextInt(3)) {
    1 -> "Mastercard"
    2 -> "Visa"
    else -> "Мир"
}

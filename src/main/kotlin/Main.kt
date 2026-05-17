package ru.netology

fun main() {
    val amount = 500
    val commission = amount * 0.075
    val minСommission = 35

    val resultCommis = if (commission <=minСommission){minСommission} else commission

    println("Сумма комиссии: ${resultCommis.toInt()} руб.")
}

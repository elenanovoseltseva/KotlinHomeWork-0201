fun main(){
    val amount = 1200      // сумма покупки
    val isRegular = false    // постоянный покупатель

    var totalAmount = amount

    if (amount >= 1001 && amount <= 10000) {
        totalAmount -= 100
    } else if (amount >= 10001){
        totalAmount -= (amount * 0.05).toInt()
    }

    // Дополнительная скидка 1%
    if (isRegular) {
        totalAmount -= (totalAmount * 0.01).toInt()
    }

    println("Итоговая сумма: $totalAmount руб.")
}
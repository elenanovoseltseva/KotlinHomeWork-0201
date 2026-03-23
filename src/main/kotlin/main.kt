fun main() {
    val minFees = 35
    val percentFees = 0.75
    val amount = 100_000

    val fees = (amount * percentFees) / 100
    val totalFees = if (fees > minFees) fees else minFees

    println(totalFees)
}
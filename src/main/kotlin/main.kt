fun main() {
    var discount = 0
    val purchase = 15000
    var finalAmount = 0.0

    when {
        (purchase > 0 && purchase <= 1000) -> {
            finalAmount = purchase.toDouble()
        }

        (purchase >= 1001 && purchase <= 10_000) -> {
            discount = 100
            finalAmount = (purchase - discount).toDouble()
        }

        (purchase >= 10_001) -> finalAmount = (purchase * 0.95)
    }
    val isRegularCustomer = true

    if (isRegularCustomer) {
        finalAmount = (finalAmount * 0.99)
    }
    val roundedAmount = kotlin.math.round(finalAmount).toInt()
    println("$roundedAmount рублей")
}
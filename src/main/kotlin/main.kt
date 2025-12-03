fun main() {
    var discount = 0
    var purchase = 15000
    var finalAmount = 0.0

    if (purchase > 0 && purchase <= 1000) {
        finalAmount = purchase.toDouble()
    } else if (purchase >= 1001 && purchase <= 10_000) {
        discount = 100
        finalAmount = (purchase - discount).toDouble()
    } else if (purchase >= 10_001) {
        finalAmount = (purchase * 0.95)
    }
    val isRegularCustomer = true

    if (isRegularCustomer) {
        finalAmount = (finalAmount * 0.99)
    }
    println(kotlin.math.round(finalAmount).toInt())
}
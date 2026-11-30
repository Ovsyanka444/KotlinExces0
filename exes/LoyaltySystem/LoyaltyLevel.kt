package exes.LoyaltySystem

enum class LoyaltyLevel(private val discount: Int) {
    FIVE(5), TEN(10), FIFTEEN(15), TWENTY(20);

    fun get_loyalty_level_mul(): Int = this.discount
}
package exes.LoyaltySystem

data class Client(private val email: String, private val cartPrice: Double, private var loyaltyLevel: LoyaltyLevel) {
    fun getEmail(): String = this.email
    fun get_cart_price() = this.cartPrice
    fun get_loyalty_level() = this.loyaltyLevel

    val get_final_cart_price: Double
        get() = cartPrice / loyaltyLevel.get_loyalty_level_mul()

    fun loyalty_level_up() {
        if (loyaltyLevel.ordinal < LoyaltyLevel.entries.size -1) {
            loyaltyLevel = LoyaltyLevel.entries[loyaltyLevel.ordinal + 1]
        }
    }
}
package exes.LoyaltySystem

fun main() {
    val client0 = Client("smetannik127@pochta.wow", 12.5, LoyaltyLevel.FIVE)
    println("${client0.getEmail()}'s cart price without any discount = ${client0.get_cart_price()}")
    println("${client0.getEmail()}'s cart price with loyalty level of ${client0.get_loyalty_level()} = ${client0.get_final_cart_price}")
    client0.loyalty_level_up()
    println("${client0.getEmail()}'s cart price with loyalty level of ${client0.get_loyalty_level()} = ${client0.get_final_cart_price}")
    client0.loyalty_level_up()
    println("${client0.getEmail()}'s cart price with loyalty level of ${client0.get_loyalty_level()} = ${client0.get_final_cart_price}")
    client0.loyalty_level_up()
    println("${client0.getEmail()}'s cart price with loyalty level of ${client0.get_loyalty_level()} = ${client0.get_final_cart_price}")

}
package exes.Coins

//Монеты и их номиналы
fun List<Coin>.getTotalMoney(): Int = this.sumOf { it.nominal_value }

fun main() {
    val wallet: List<Coin> = listOf(Coin.ONE_HUNDRED, Coin.FIFTEEN, Coin.FIFTEEN, Coin.TEN, Coin.FIVE, Coin.FIVE)

    println(wallet.getTotalMoney())
}
package exes.ItemsRarity

enum class Rarity(private val color: String, private val multiplier: Double) {
    S("Orange", 2.5), A("Purple", 1.8), B("Blue", 1.5), C("Green", 1.0);

    fun getMultiplier(): Double = this.multiplier
}
package exes.ItemsRarity

data class Item(private val itemName: String, private val basicDamage: Double, private val itemRarity: Rarity) {
    fun getName(): String = this.itemName
    fun get_basic_dmg(): Double = this.basicDamage
    fun get_item_rarity() = this.itemRarity

    fun get_total_dmg(): Double = basicDamage * itemRarity.getMultiplier()
}
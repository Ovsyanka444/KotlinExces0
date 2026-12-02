package exes.ItemsRarity

fun main() {
    val platinumSword = Item("Sword", 1.2, Rarity.S)
    println("${platinumSword.getName()}(${platinumSword.get_item_rarity()}) dmg = ${platinumSword.get_total_dmg()}\n")

    val accurate_wooden_bow = Item("Bow", 0.6, Rarity.B)
    println("${accurate_wooden_bow.getName()}(${accurate_wooden_bow.get_item_rarity()}) dmg = ${accurate_wooden_bow.get_total_dmg()}")
}
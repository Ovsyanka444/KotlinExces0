package exes.Figures

class Rectangle(figureName: String, private val height: Double, private val width: Double): Shape(figureName) {
    override fun getArea(): Double = this.height * this.width

    constructor(height: Double, width: Double): this("Rectangle", height, width)
}
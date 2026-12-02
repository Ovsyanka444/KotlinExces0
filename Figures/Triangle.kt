package exes.Figures

class Triangle(figureName: String, private val base: Double, private val height: Double): Shape(figureName) {
    override fun getArea(): Double = this.base * this.height / 2

    constructor(base: Double, height: Double): this("Triangle", base, height)
}
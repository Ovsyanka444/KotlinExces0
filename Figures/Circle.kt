package exes.Figures
import kotlin.math.PI
import kotlin.math.pow

class Circle(figureName: String, private val radius: Double): Shape(figureName) {
    override fun getArea(): Double = PI * (this.radius.pow(2))

    constructor(radius: Double): this("Circle", radius)
}
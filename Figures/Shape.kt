package exes.Figures

abstract class Shape(private val figureName: String) {
    abstract fun getArea(): Double

    fun get_figure_name(): String = this.figureName
}
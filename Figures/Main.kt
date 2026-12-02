package exes.Figures

fun main() {
    val shapeList: List<Shape> = listOf(Rectangle(12.0, 12.5), Triangle(15.5, 13.0), Circle(12.5))

    for (shape in shapeList) {
        println("${shape.get_figure_name()}'s area: ${shape.getArea()}")
    }
}
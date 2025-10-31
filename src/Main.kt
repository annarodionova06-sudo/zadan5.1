fun main() {
    // Создаем объект треугольника
    val triangle = Triangle()
    // Вводим координаты вершин треугольника
    triangle.inputTriangle()

    // Создаем объект проверяемой точки
    val testPoint = Point()
    println("Введите координаты проверяемой точки:")
    // Вводим координаты точки для проверки
    testPoint.inputPoint("P")

    // Проверяем и выводим результат
    if (triangle.isPointInside(testPoint)) {
        println("Точка находится ВНУТРИ треугольника")
    } else {
        println("Точка находится ВНЕ треугольника")
    }
}
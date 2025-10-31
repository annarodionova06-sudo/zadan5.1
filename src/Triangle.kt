class Triangle {
    // Свойство: массив из трех точек - вершин треугольника
    val points = Array(3) { Point() }

    // Метод для ввода координат всех трех вершин треугольника
    fun inputTriangle() {
        println("Введите координаты треугольника:")
        // Последовательно вводим точки A, B, C
        points[0].inputPoint("A")
        points[1].inputPoint("B")
        points[2].inputPoint("C")
    }

    // Метод проверки находится ли точка внутри треугольника
    fun isPointInside(testPoint: Point): Boolean {
        // Вычисляем площадь всего треугольника ABC
        val areaABC = calculateArea(points[0], points[1], points[2])
        // Вычисляем площадь треугольника PBC (точка P + сторона BC)
        val areaPBC = calculateArea(testPoint, points[1], points[2])
        // Вычисляем площадь треугольника PAC (точка P + сторона AC)
        val areaPAC = calculateArea(points[0], testPoint, points[2])
        // Вычисляем площадь треугольника PAB (точка P + сторона AB)
        val areaPAB = calculateArea(points[0], points[1], testPoint)

        // Точка внутри если сумма площадей PBC+PAC+PAB равна площади ABC
        return areaABC == areaPBC + areaPAC + areaPAB
    }

    // Приватный метод для вычисления площади треугольника по трем точкам
    private fun calculateArea(p1: Point, p2: Point, p3: Point): Double {
        // Используем формулу площади через координаты вершин
        return Math.abs(
            (p1.x * (p2.y - p3.y) +
                    p2.x * (p3.y - p1.y) +
                    p3.x * (p1.y - p2.y)) / 2.0
        )
    }
}
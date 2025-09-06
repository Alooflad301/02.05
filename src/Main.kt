fun main() {
    println("Введите целое число n:")
    val nInput = readLine()
    println("Введите основание степени x:")
    val xInput = readLine()

    if (nInput.isNullOrBlank() || xInput.isNullOrBlank()) {
        println("Ошибка: введены пустые значения.")
        return
    }

    val n = nInput.toLongOrNull()
    val x = xInput.toLongOrNull()

    if (n == null || x == null || x == 0L) {
        println("Ошибка: убедитесь, что оба значения целые числа и x не равно нулю.")
        return
    }

    if (n == 1L) {
        println("Показатель y = 0 (так как x^0 = 1)")
        return
    }

    if (x == 1L) {
        if (n == 1L) {
            println("Любое y подходит, так как 1^y = 1")
        } else {
            println("Целочисленный показатель не существует.")
        }
        return
    }

    var yFound: Long? = null

    val maxY = 60
    for (y in 1..maxY) {
        val power = Math.pow(x.toDouble(), y.toDouble())
        if (power > n.toDouble() + 1e-9) {
            break
        }
        if (Math.abs(power - n.toDouble()) < 1e-9) {
            yFound = y.toLong()
            break
        }
    }

    if (yFound != null) {
        println("Целочисленный показатель y = $yFound")
    } else {
        println("Целочисленный показатель не существует.")
    }
}
import kotlin.math.ln
import kotlin.math.sqrt

// Выносим тяжелую логику в отдельную функцию.
// JIT-компилятор отслеживает вызовы именно на уровне методов.
fun heavyComputation(limit: Int): Double {
    var result = 0.0
    for (i in 1..limit) {
        // Делаем бессмысленную, но нагружающую процессор математику.
        // Используем деление и умножение, чтобы сымитировать нагрузку.
        result += (ln(i.toDouble()) * sqrt(i.toDouble())) / 1.5
    }
    return result
}

fun main() {
    println("=== Запуск демонстрации JIT-компилятора ===")

    val totalBatches = 50       // Сколько раз будем делать замер
    val callsPerBatch = 5_000   // Сколько вызовов функции в одном замере
    val loopLimit = 1_000       // Сложность одного вызова

    var globalResult = 0.0      // Аккумулятор, чтобы JIT не удалил код как "мертвый" (Dead Code Elimination)

    for (batch in 1..totalBatches) {
        val startTime = System.nanoTime()

        // Выполняем пачку вызовов
        for (i in 0 until callsPerBatch) {
            globalResult += heavyComputation(loopLimit)
        }

        val endTime = System.nanoTime()

        // Переводим наносекунды в миллисекунды для наглядности
        val durationMs = (endTime - startTime) / 1_000_000.0

        // Красиво форматируем вывод
        val batchStr = batch.toString().padStart(2, '0')
        val timeStr = String.format("%.2f", durationMs).padStart(8, ' ')

        println("[Батч $batchStr] Время выполнения $callsPerBatch вызовов: $timeStr мс")

        // Даем небольшую паузу. JIT-компиляция происходит в параллельных (фоновых) потоках.
        // Пауза позволяет логам JIT-компилятора красиво вклиниться между нашими принтами.
        Thread.sleep(50)
    }

    // Выводим результат, чтобы обмануть JIT (иначе он поймет, что мы ничего не делаем с данными, и вырежет весь цикл)
    println("=== Готово! Контрольная сумма: $globalResult ===")
}
import java.util.*
import kotlin.system.exitProcess

fun main() {
    while (true) {
        println("\n=== ОБРАБОТКА МАССИВОВ И КОЛЛЕКЦИЙ ===")
        println("1. Подсчет различных цифр в двумерном массиве")
        println("2. Проверка симметричности матрицы")
        println("3. Шифрование/дешифрование текста")
        println("4. Пересечение массивов")
        println("5. Группировка слов по буквам")
        println("0. Выход")
        print("Выберите задачу (0-5): ")
        try {
            when (readLine()?.toIntOrNull() ?: -1) {
                1 -> task1()
                2 -> task2()
                3 -> task3()
                4 -> task4()
                5 -> task5()
                0 -> {
                    println("Выход из программы.")
                    exitProcess(0)
                }
                else -> println("Неверный выбор. Попробуйте снова.")
            }
        } catch (e: Exception) {
            println("Ошибка: ${e.message}")
        }
    }
}
fun task1() {
    println("\n=== ЗАДАЧА 1: ПОДСЧЕТ РАЗЛИЧНЫХ ЦИФР ===")
    try {
        print("Введите количество строк: ")
        val rows = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Некорректное количество строк")
        if (rows <= 0) throw IllegalArgumentException("Количество строк должно быть положительным")

        print("Введите количество столбцов: ")
        val cols = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Некорректное количество столбцов")
        if (cols <= 0) throw IllegalArgumentException("Количество столбцов должно быть положительным")

        val matrix = Array(rows) { IntArray(cols) }
        println("Введите $rows строк по $cols трехзначных чисел:")
        for (i in 0 until rows) {
            print("Строка ${i + 1}: ")
            val input = readLine()?.split("\\s+".toRegex()) ?: throw IllegalArgumentException("Ошибка чтения строки")

            if (input.size != cols) throw IllegalArgumentException("Неверное количество чисел в строке")

            for (j in 0 until cols) {
                val num = input[j].toIntOrNull() ?: throw IllegalArgumentException("Некорректное число: ${input[j]}")
                if (num < 100 || num > 999) throw IllegalArgumentException("Число должно быть трехзначным: $num")
                matrix[i][j] = num
            }
        }
        val uniqueDigits = mutableSetOf<Char>()
        for (i in 0 until rows) {
            for (j in 0 until cols) {
                matrix[i][j].toString().forEach { uniqueDigits.add(it) }
            }
        }
        println("\nВведенный массив:")
        for (i in 0 until rows) {
            for (j in 0 until cols) {
                print("${matrix[i][j]}\t")
            }
            println()
        }
        println("В массиве использовано ${uniqueDigits.size} различных цифр: ${uniqueDigits.sorted().joinToString(", ")}")

    } catch (e: Exception) {
        println("Ошибка ввода: ${e.message}")
    }
}
fun task2() {
    println("\n=== ЗАДАЧА 2: ПРОВЕРКА СИММЕТРИЧНОСТИ МАТРИЦЫ ===")

    try {
        val size = 5
        val matrix = Array(size) { IntArray(size) }
        println("Введите матрицу 5x5:")
        for (i in 0 until size) {
            print("Строка ${i + 1}: ")
            val input = readLine()?.split("\\s+".toRegex()) ?: throw IllegalArgumentException("Ошибка чтения строки")

            if (input.size != size) throw IllegalArgumentException("Неверное количество чисел в строке. Должно быть $size")

            for (j in 0 until size) {
                matrix[i][j] = input[j].toIntOrNull() ?: throw IllegalArgumentException("Некорректное число: ${input[j]}")
            }
        }
        var isSymmetric = true
        for (i in 0 until size) {
            for (j in i + 1 until size) {
                if (matrix[i][j] != matrix[j][i]) {
                    isSymmetric = false
                    break
                }
            }
            if (!isSymmetric) break
        }
        println("\nВведенная матрица:")
        for (i in 0 until size) {
            for (j in 0 until size) {
                print("${matrix[i][j]}\t")
            }
            println()
        }
        if (isSymmetric) {
            println("Матрица симметрична относительно главной диагонали")
        } else {
            println("Матрица НЕ симметрична относительно главной диагонали")
        }
    } catch (e: Exception) {
        println("Ошибка ввода: ${e.message}")
    }
}
fun task3() {
    println("\n=== ЗАДАЧА 3: ШИФРОВАНИЕ/ДЕШИФРОВАНИЕ ===")
    try {
        val alphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЬЫЪЭЮЯ"
        print("Введите перестановку алфавита (33 символа через пробел): ")
        val permutationInput = readLine()?.split("\\s+".toRegex()) ?: throw IllegalArgumentException("Ошибка чтения перестановки")
        if (permutationInput.size != 33) throw IllegalArgumentException("Должно быть 33 символа")
        val permutation = IntArray(33)
        for (i in 0 until 33) {
            permutation[i] = permutationInput[i].toIntOrNull() ?: throw IllegalArgumentException("Некорректное число: ${permutationInput[i]}")
        }
        if (permutation.toSet().size != 33) throw IllegalArgumentException("Номера должны быть уникальными")
        if (permutation.any { it < 1 || it > 33 }) throw IllegalArgumentException("Номера должны быть от 1 до 33")
        print("Зашифровать (1) или расшифровать (2)? ")
        val mode = readLine()?.toIntOrNull() ?: throw IllegalArgumentException("Некорректный выбор режима")
        if (mode != 1 && mode != 2) throw IllegalArgumentException("Выберите 1 (шифрование) или 2 (дешифрование)")
        print("Введите ключевое слово: ")
        val key = readLine()?.uppercase(Locale.getDefault()) ?: throw IllegalArgumentException("Ошибка чтения ключа")
        if (key.isEmpty()) throw IllegalArgumentException("Ключевое слово не может быть пустым")
        print("Введите текст: ")
        val text = readLine()?.uppercase(Locale.getDefault()) ?: throw IllegalArgumentException("Ошибка чтения текста")
        if (text.isEmpty()) throw IllegalArgumentException("Текст не может быть пустым")
        val charToIndex = mutableMapOf<Char, Int>()
        val indexToChar = mutableMapOf<Int, Char>()
        for (i in 0 until 33) {
            val char = alphabet[i]
            val indexInPermutation = permutation[i] - 1
            charToIndex[char] = indexInPermutation
            indexToChar[indexInPermutation] = char
        }
        val result = StringBuilder()
        var keyIndex = 0
        for (char in text) {
            if (char == ' ') {
                result.append(' ')
                continue
            }
            if (!alphabet.contains(char)) {
                throw IllegalArgumentException("Символ '$char' не найден в алфавите")
            }
            val currentKeyChar = key[keyIndex % key.length]
            val shift = charToIndex[currentKeyChar] ?: throw IllegalArgumentException("Ошибка в ключе")
            val currentCharIndex = charToIndex[char] ?: throw IllegalArgumentException("Ошибка в тексте")
            val newIndex = if (mode == 1) {
                (currentCharIndex + shift) % 33
            } else {
                (currentCharIndex - shift + 33) % 33
            }
            result.append(indexToChar[newIndex] ?: throw IllegalArgumentException("Ошибка преобразования"))
            keyIndex++
        }
        println("Результат: ${result.toString()}")
    } catch (e: Exception) {
        println("Ошибка: ${e.message}")
    }
}
fun task4() {
    println("\n=== ЗАДАЧА 4: ПЕРЕСЕЧЕНИЕ МАССИВОВ ===")
    try {
        print("Введите первый массив (числа через пробел): ")
        val array1 = readLine()?.split("\\s+".toRegex())?.mapNotNull { it.toIntOrNull() }
            ?: throw IllegalArgumentException("Ошибка чтения первого массива")
        print("Введите второй массив (числа через пробел): ")
        val array2 = readLine()?.split("\\s+".toRegex())?.mapNotNull { it.toIntOrNull() }
            ?: throw IllegalArgumentException("Ошибка чтения второго массива")
        val freq1 = array1.groupingBy { it }.eachCount()
        val freq2 = array2.groupingBy { it }.eachCount()
        val intersection = mutableListOf<Int>()
        for ((num, count1) in freq1) {
            val count2 = freq2[num] ?: 0
            val minCount = minOf(count1, count2)
            repeat(minCount) { intersection.add(num) }
        }
        intersection.sort()
        println("Первый массив: ${array1.joinToString(", ", "[", "]")}")
        println("Второй массив: ${array2.joinToString(", ", "[", "]")}")
        println("Пересечение: ${intersection.joinToString(", ", "[", "]")}")
    } catch (e: Exception) {
        println("Ошибка ввода: ${e.message}")
    }
}
fun task5() {
    println("\n=== ЗАДАЧА 5: ГРУППИРОВКА СЛОВ ПО БУКВАМ ===")
    try {
        print("Введите слова через пробел: ")
        val words = readLine()?.split("\\s+".toRegex())?.filter { it.isNotBlank() }
            ?: throw IllegalArgumentException("Ошибка чтения слов")
        if (words.isEmpty()) throw IllegalArgumentException("Список слов не может быть пустым")
        val groups = words.groupBy { word ->
            word.lowercase().toCharArray().sorted().joinToString("")
        }
        println("\nГруппы слов:")
        groups.values.forEachIndexed { index, group ->
            if (group.size > 1) {
                println("Группа ${index + 1}: ${group.joinToString(", ", "\"", "\"")}")
            }
        }
        val singleWords = groups.values.filter { it.size == 1 }.flatten()
        if (singleWords.isNotEmpty()) {
            println("Одиночные слова: ${singleWords.joinToString(", ", "\"", "\"")}")
        }
    } catch (e: Exception) {
        println("Ошибка ввода: ${e.message}")
    }
}
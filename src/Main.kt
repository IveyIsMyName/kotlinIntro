import java.util.Scanner

fun main() {
    val numbers = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    for (i in 0..9 step 2) {
        println(numbers[i])
    }

    //-------------------------------------------//

    val numbers1 = arrayOf(-5, 0, 3, 10, -2, 8, 15, 7, -1, 20)

    for (number in numbers1) {
        val category = when {
            number < 0 -> "negative"
            number == 0 -> "zero"
            number in 1..9 -> "small"
            else -> "big"
        }
        println("$number is $category")
    }

    //------------------------------------------------//

    val n = readln().toInt()

    val arr = (-n..n).toList().toIntArray()

    for (i in 0 until arr.size step 2) {
        println(arr[i])
    }

    for (i in 0 until arr.size) {
        when {
            arr[i] < 0 -> println("minus")
            arr[i] == 0 -> println("zero")
            arr[i] > 0 && arr[i] % 2 == 0 -> println("even")
            arr[i] > 0 && arr[i] % 2 != 0 -> println("odd")
        }
    }
}
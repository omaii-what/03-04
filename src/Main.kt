fun main() {
    print("Введите первый массив: ")
    val arr1 = readLine()!!.split(" ").map { it.toInt() }

    print("Введите второй массив: ")
    val arr2 = readLine()!!.split(" ").map { it.toInt() }

    val result = mutableListOf<Int>()
    val temp = arr2.toMutableList()
    for (num in arr1) {
        if (temp.contains(num)) {
            result.add(num)
            temp.remove(num)
        }
    }

    println("Повторяются: ${result.sorted().joinToString()}")
}
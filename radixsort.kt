fun radixSort(list: MutableList<Int>) {
    if (list.isEmpty()) {
        return
    }

    val max = list.maxOrNull() ?: 0
    var exp = 1

    while (max / exp > 0) {
        countingSortByDigit(list, exp)
        exp *= 10
    }
}

private fun countingSortByDigit(list: MutableList<Int>, exp: Int) {
    val n = list.size
    val output = IntArray(n)
    val count = IntArray(10) { 0 }

    for (i in 0 until n) {
        val digit = (list[i] / exp) % 10
        count[digit]++
    }

    for (i in 1 until 10) {
        count[i] += count[i - 1]
    }

    for (i in n - 1 downTo 0) {
        val digit = (list[i] / exp) % 10
        output[count[digit] - 1] = list[i]
        count[digit]--
    }

    for (i in 0 until n) {
        list[i] = output[i]
    }
}

fun main() {
    
    val numbers1 = mutableListOf(178, 95, 55, 70, 842, 44, 8, 26)
    println("--- Example 1 ---")
    println("Original list: $numbers1")
    radixSort(numbers1)
    println("Sorted list:   $numbers1")
    println() 

    
    val numbers2 = mutableListOf(329, 457, 657, 839, 436, 720, 355)
    println("--- Example 2 ---")
    println("Original list: $numbers2")
    radixSort(numbers2)
    println("Sorted list:   $numbers2")
}
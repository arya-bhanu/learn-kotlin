fun main() {
    println("hello")
}


fun rowSumOddNumbers(n: Int): Int {
    // your code here
    var sum = 0
    var start = 1
    for (i in 1..n) {

        for (j in 1..i) {
            if (i == n) {
                sum += start
            }
            start += 2
        }
    }

    return sum
}
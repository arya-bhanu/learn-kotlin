fun main() {
    println("hello")
}

fun maxRot(n: Long): Long {
    // your code
    var max = n
    val charS = n.toString().toCharArray()
    var i = 0
    while (i < charS.size - 1) {
        var k = i
        var j = k + 1
        while (j < charS.size) {
            val temp = charS[j]
            charS[j] = charS[k]
            charS[k] = temp
            j++
            k++
        }
        max = maxOf(max, charS.concatToString().toLong())
        i++
    }
    return max
}
fun main() {
    println("hello")
}

fun getCount(str : String) : Int {
    var counter = 0
    for (s in str) {
        if (s == 'a' || s == 'i' || s == 'u' || s == 'e' || s == 'o') {
            counter++
        }
    }
    return counter
}
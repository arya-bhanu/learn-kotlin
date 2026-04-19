fun main() {
    println("hello")
}


fun accum(s:String) : String {
    // your code

    val sb = StringBuilder()


    for (i in s.indices) {
        for (j in 0..i) {
            if (j == 0) {
                sb.append(s[i].uppercaseChar())
            } else {
                sb.append(s[i].lowercaseChar())
            }
        }
        if (i != s.lastIndex) {
            sb.append("-")
        }
    }

    return sb.toString()
}
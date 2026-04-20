fun main() {
    println("hello")
}

fun containAllRots(strng:String, arr:ArrayList<String>):Boolean {
    // your code
    if (strng == "") return true
    val sets = mutableSetOf<String>()
    for (str in arr) {
        sets.add(str)
    }

    val totalStr = buildString { append(strng); append(strng) }

    for (i in strng.indices) {
        val strBuild = StringBuilder()
        var j = i
        var iterator = 0
        while (iterator < strng.length) {
            strBuild.append(totalStr[j])
            ++j
            ++iterator
        }

        if (!sets.contains(strBuild.toString())) {
            return false
        }
    }

    return true
}

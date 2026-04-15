import java.util.Stack

fun main() {
    println("hello")
}

fun decode(str: String): Int {
    var counter = 0
    val romanNumbers : Map<Char, Int> = mapOf('I' to 1,'V' to 5, 'X' to 10,'L' to 50, 'C' to 100, 'D' to 500, 'M' to 1000 )
    val stacks = Stack<Int>()
    for (c in str) {

        if (stacks.isEmpty()) {
            stacks.add(romanNumbers[c])
            continue
        }

        val peeked = stacks.peek()
        val romNum = romanNumbers[c]
        if(peeked != null && romNum != null) {
            if (romNum <= peeked) {
                counter += stacks.pop()
                stacks.add(romanNumbers[c])
            } else {
                counter -= stacks.pop()
                stacks.add(romanNumbers[c])
            }
        }
    }

    if (stacks.isNotEmpty()){
        counter += stacks.pop()
    }

    return counter
}
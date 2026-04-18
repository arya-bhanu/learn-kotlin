import kotlin.math.ceil

fun main() {
    println("hello")
}


fun movie(card:Int, ticket:Int, perc:Double):Int {
    var loop = 1
    // your code
    var ticketPrice = ticket
    var sysB = ticket.toDouble() * perc
    var acc = sysB + card
    while (ticketPrice <= ceil(acc)) {
        ticketPrice += ticket
        sysB *= perc
        acc += sysB
        ++loop
    }
    return loop
}
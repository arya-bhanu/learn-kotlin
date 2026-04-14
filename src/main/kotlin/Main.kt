import kotlin.math.pow
import kotlin.math.sqrt

fun main() {
    println("hello")
}

fun dist(v:Double, mu:Double):Double { // suppose reaction time is 1
    val vConv = v / 3.6
    val g = 9.81
    return (vConv.pow(2.0) / (2 * mu * g)) + (vConv * 1)
}

fun speed(d:Double, mu:Double):Double { // suppose reaction time is 1
    val g = 9.81
    val vConv = mu * g * (sqrt(1 + (2 * d) / (mu * g)) - 1)

    return vConv * 3.6
}
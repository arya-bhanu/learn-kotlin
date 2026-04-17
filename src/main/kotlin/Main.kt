fun main() {
    println("hello")
}

fun makeComplement(dna : String) : String {
    val arrDna = dna.toCharArray()
    for (i in arrDna.indices) {
        println(arrDna[i])
      when (arrDna[i]) {
          'A' -> arrDna[i] = 'T'
          'T' -> arrDna[i] = 'A'
          'G' -> arrDna[i] = 'C'
          'C' -> arrDna[i] = 'G'
      }
    }
    return arrDna.concatToString()
}
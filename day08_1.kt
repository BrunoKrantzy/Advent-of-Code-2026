
fun main() {

    /*
    Seed: kpscdgjf
    Password start: 1449
    Password length: 16
    */

    val seed = StringBuilder("kpscdgjf")
    val start = 1449
    val lg = 16
    var n = 0
    var i = 1

    while (true) {
        var nLet = seed.substring(n, n+i)
        nLet = nLet.reversed()
        seed.append(nLet)
        n++
        i++
        if (seed.length >= 2000)
            break
    }

    val rep = seed.substring(start-1, (start-1)+lg)
    println(rep)
}

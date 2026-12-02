
fun main() {

    val inLines = readInput("input02_1")
    //val inLines = readInput("test02_1")

    val mapPattern = mutableMapOf<Char, Int>()
    mapPattern['r'] = 1
    mapPattern['o'] = 2
    mapPattern['y'] = 3
    mapPattern['g'] = 4
    mapPattern['b'] = 5
    mapPattern['v'] = 6

    var rep1 = 0
    val lgPat = 6
    var numPat = 1
    var posInPat = 1

    inLines[0].forEach { color ->
        val vColor = mapPattern[color]

        if (vColor!! == posInPat) {
            numPat++
            rep1 += lgPat
        }
        else if (vColor > posInPat) {
            rep1 += vColor - posInPat
            posInPat = vColor
        }
        else {
            numPat++
            val offset = (lgPat - posInPat) + vColor
            rep1 += offset
            posInPat = vColor
        }
    }
    println("Prob_1 : $rep1")


    val mapNewPattern = mutableMapOf<Char, Int>()
    inLines[0].forEach { color ->
        if (mapNewPattern.containsKey(color))
            mapNewPattern[color] = mapNewPattern[color]!! + 1
        else
            mapNewPattern[color] = 1
    }

    var rep2 = 1 // si présence des 6 lettres
    val lgNewPat = mapNewPattern.size
    val difPattern = lgPat - lgNewPat
    rep2 -= difPattern

    mapNewPattern.forEach { _, i ->
        rep2 += (lgPat-1) + lgPat * (i-1)
    }
    println("Prob_2 : $rep2")
}



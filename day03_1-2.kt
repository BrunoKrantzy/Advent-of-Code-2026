import kotlin.math.abs

fun main() {

    val inLines = readInput("input03_1")
    //val inLines = readInput("test03_1")

    val l = inLines[0].length
    val h = inLines.size

    val tabIn = Array(h) { Array(l) { ' ' } }
    val mapIn = mutableMapOf<Pair<Int, Int>, Char>()
    inLines.forEachIndexed { ixL, line ->
        line.forEachIndexed { ixC, c ->
            tabIn[ixL][ixC] = c
            if (c == '#') {
                val pair = Pair(ixL, ixC)
                mapIn[pair] = c
            }
        }
    }

    var rep1 = 0
    tabIn.forEachIndexed { ixL, line ->
        line.forEachIndexed { ixC, c ->
            if (c == '#') {
                for (i in ixC+1 until l) {
                    if (tabIn[ixL][i] == '#') {
                        val sqSize = i - ixC
                        val p3 = Pair(ixL+sqSize, ixC)
                        val p4 = Pair(ixL+sqSize, ixC+sqSize)
                        if (mapIn.containsKey(p3) && mapIn.containsKey(p4))
                            rep1++
                    }
                }
            }
        }
    }
    println("Prob_1 : $rep1")


    var rep2 = 0
    tabIn.forEachIndexed { ixL, line ->
        line.forEachIndexed { ixC, c ->
            if (c == '#') {
                for (i in ixL+1 until l) {
                    for (j in 0 until l) {
                        if (j != ixC && tabIn[i][j] == '#') {
                            val difL1 = i - ixL
                            val difC1 = abs(j - ixC)
                            val x3L = ixL + difC1
                            val x4L = x3L + difL1
                            var x3C = -1
                            var x4C = -1
                            if (j < ixC) {
                                x3C = ixC + difL1
                                x4C = difC1 - x3C
                            }
                            else {
                                x3C = ixC - difL1
                                x4C = difC1 + x3C
                            }
                            val p3 = Pair(x3L, x3C)
                            val p4 = Pair(x4L, x4C)
                            if (mapIn.containsKey(p3) && mapIn.containsKey(p4))
                                rep2++
                        }
                    }
                }
            }
        }
    }
    println("Prob_2 : ${rep1 + rep2}")
}


fun main() {

    val inLines = readInput("input10_1").toMutableList()
    //val inLines = readInput("test10_1").toMutableList()
    inLines.add("")

    var lstGrids = mutableListOf<MutableList<String>>()
    var mapGridsSize = mutableMapOf<Int, Pair<Int, Int>>()
    val lBloc = mutableListOf<String>()
    var numLine = 0
    var numBloc = 1
    var l = 0

    inLines.forEach { line ->
        numLine++
        if (line.isEmpty()) {
            lstGrids.add(lBloc.toMutableList())
            mapGridsSize[numBloc] = Pair(l, lBloc.size)
            lBloc.clear()
            numBloc++
        }
        else {
            l = line.length
            lBloc.add(line)
        }
    }

    var gridLab: Array<IntArray>
    val lstNumDep = mutableListOf<Int>()

    fun trtGrid(n:Int, m:Int, grid:Array<IntArray>, robots: MutableList<Pair<Int, Int>>, shelters: MutableList<Pair<Int, Int>>) {
        var nbDepSum = 0
        robots.forEach { robot ->
            var minDep = Int.MAX_VALUE
            shelters.forEach { shelter ->
                // modifier l'état du shelter pour le rendre accessible
                grid[shelter.first][shelter.second] = 0
                val nbDep = calculThePath(n, m, grid, robot, shelter)
                if (nbDep > 0)
                    minDep = minOf(minDep, nbDep)
                // annuler la modification
                grid[shelter.first][shelter.second] = 1
            }
            nbDepSum += minDep
        }
        lstNumDep.add(nbDepSum)
    }

    numBloc = 0
    lstGrids.forEach { bloc ->
        val lstPosRobot = mutableListOf<Pair<Int, Int>>()
        val lstPosShelter = mutableListOf<Pair<Int, Int>>()
        numBloc++
        val p = mapGridsSize[numBloc]!!
        gridLab = Array (p.second) { IntArray(p.first) { -1 } }
        var numL = 0
        bloc.forEach { l ->
            l.forEachIndexed { ix, ch ->
                when (ch) {
                    '@' -> {
                        lstPosRobot.add(Pair(numL, ix))
                        gridLab[numL][ix] = 1
                    }
                    'S' -> {
                        lstPosShelter.add(Pair(numL, ix))
                        gridLab[numL][ix] = 1 // inaccessible par défaut
                    }
                    '#' -> {
                        gridLab[numL][ix] = 1
                    }
                    '.' -> {
                        gridLab[numL][ix] = 0
                    }
                }
            }
            numL++
        }
        val n = mapGridsSize[numBloc]!!.second
        val m = mapGridsSize[numBloc]!!.first
        trtGrid(n, m, gridLab, lstPosRobot, lstPosShelter)
    }

    var rep = lstNumDep.first().toLong()
    for (i in 1 until lstNumDep.size) {
        val v = lstNumDep[i]
        rep *= v
    }
    println("Prob_1 : $rep")
}


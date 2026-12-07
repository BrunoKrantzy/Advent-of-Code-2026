
fun main() {

    val inLines = readInput("input07_1")
    //val inLines = readInput("test07_1")

    data class PosLoc(var x: Int, var y: Int) {
        var key = ""
        var type = ""
        var dep1 = 0
        var dep2 = 0
        var cibleA = ""
        var cibleZ = ""
    }

    var lstInst = mutableListOf<PosLoc>()
    var mapLoc = mutableMapOf<String, PosLoc>()

    for (str in inLines) {
        var regOK = false
        var regex = "([A-Z]+) is at (\\d+),(\\d+)".toRegex()
        var match = regex.find(str)
        if (match != null) {
            regOK = true
            val k = match.groupValues[1]
            val v1 = match.groupValues[2].toInt()
            val v2 = match.groupValues[3].toInt()
            val pl = PosLoc(v1, v2)
            pl.key = k
            pl.type = "at"
            mapLoc[k] = pl
        }

        regex = "([A-Z]+) is (([+\\-])\\d+),(([+\\-])\\d+) from ([A-Z]+)".toRegex()
        match = regex.find(str)
        if (match != null) {
            regOK = true
            val k = match.groupValues[1]
            val v1 = match.groupValues[2].toInt()
            val v2 = match.groupValues[4].toInt()
            val cible = match.groupValues[6]
            val pl = PosLoc(Int.MIN_VALUE, Int.MIN_VALUE)
            pl.key = k
            pl.type = "from"
            pl.cibleA = cible
            pl.dep1 = v1
            pl.dep2 = v2
            mapLoc[k] = pl
            lstInst.add(pl)

            if (!mapLoc.containsKey(cible)) {
                val pl2 = PosLoc(Int.MIN_VALUE, Int.MIN_VALUE)
                pl2.key = cible
                pl2.type = "from"
                pl2.cibleA = k
                pl2.dep1 = -v1
                pl2.dep2 = -v2
                mapLoc[cible] = pl2
                lstInst.add(pl2)
            }
        }

        regex = "([A-Z]+) is between ([A-Z]+) and ([A-Z]+)".toRegex()
        match = regex.find(str)
        if (match != null) {
            regOK = true
            val k = match.groupValues[1]
            val cibleA = match.groupValues[2]
            val cibleZ = match.groupValues[3]
            val pl = PosLoc(Int.MIN_VALUE, Int.MIN_VALUE)
            pl.key = k
            pl.type = "between"
            pl.cibleA = cibleA
            pl.cibleZ = cibleZ
            mapLoc[k] = pl
            lstInst.add(pl)
        }
    }

    while (mapLoc["SHOVEL"]!!.x == Int.MIN_VALUE) {
        lstInst.forEach {
            val k = it.key
            when (it.type) {
                "from" -> {
                    if (it.x == Int.MIN_VALUE) {
                        if (mapLoc.containsKey(it.cibleA)) {
                            if (mapLoc[it.cibleA]!!.x != Int.MIN_VALUE) {
                                val vAx = mapLoc[it.cibleA]!!.x
                                val vAy = mapLoc[it.cibleA]!!.y
                                val nx = it.dep1 + vAx
                                val ny = it.dep2 + vAy
                                if (mapLoc.containsKey(k)) {
                                    mapLoc[k]!!.x = nx
                                    mapLoc[k]!!.y = ny
                                }
                            }
                        }
                    }
                }

                "between" -> {
                    if (it.x == Int.MIN_VALUE) {
                        if (mapLoc.containsKey(it.cibleA) && mapLoc.containsKey(it.cibleZ)) {
                            if (mapLoc[it.cibleA]!!.x != Int.MIN_VALUE && mapLoc[it.cibleZ]!!.x != Int.MIN_VALUE) {
                                val vAx = mapLoc[it.cibleA]!!.x
                                val vAy = mapLoc[it.cibleA]!!.y
                                val vZx = mapLoc[it.cibleZ]!!.x
                                val vZy = mapLoc[it.cibleZ]!!.y

                                var difX = (maxOf(vAx, vZx) - minOf(vAx, vZx))
                                if (difX % 2 != 0)
                                    difX = (difX / 2) + 1
                                else
                                    difX /= 2
                                val v1 = minOf(vAx, vZx) + difX

                                var difY = (maxOf(vAy, vZy) - minOf(vAy, vZy))
                                if (difY % 2 != 0)
                                    difY = (difY / 2) + 1
                                else
                                    difY /= 2
                                val v2 = minOf(vAy, vZy) + difY

                                mapLoc[k]!!.x = v1
                                mapLoc[k]!!.y = v2
                            }
                        }
                    }
                }
            }
        }
    }

    println("Prob_1 : ${mapLoc["SHOVEL"]!!.x},${mapLoc["SHOVEL"]!!.y}")
}

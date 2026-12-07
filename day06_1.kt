
fun main() {

    val inLines = readInput("input06_1")
    //val inLines = readInput("test06_1")

    var rep = 0
    var mapIDs = mutableMapOf<Int, MutableSet<Int>>()

    inLines.forEach {
        val id = it.substringBefore('-').toInt()
        val suiteID = it.substringAfter('-')
        val lstSuiteID = suiteID.split(",")
        val set = mutableSetOf<Int>()
        lstSuiteID.forEach { v ->
            set.add(v.toInt())
        }

        if (mapIDs.containsKey(id))
            mapIDs[id]!!.addAll(set)
        else
            mapIDs[id] = set

        set.forEach { el ->
            if (mapIDs.containsKey(el))
                mapIDs[el]!!.add(id)
            else
                mapIDs[el] = mutableSetOf(id)
        }
    }

    val lstAngles = mutableListOf<Int>()
    mapIDs.forEach {
        val k = it.key
        val v = it.value.size
        if (v == 2)
            lstAngles.add(k)
    }

    var idA = lstAngles[0]
    val lstLiensA = mutableListOf<Int>()
    lstLiensA.addAll(mapIDs[idA]!!)
    val lstDoublA = mutableListOf<Int>()

    while (true) {
        val lstLiensA1 = mutableListOf<Int>()
        lstLiensA.forEach {
            lstLiensA1.addAll(mapIDs[it]!!)
        }
        val lst = mutableListOf<Int>()
        val lstDoublons = mutableListOf<Int>()
        lstLiensA1.forEach { id ->
            if (lst.contains(id) && id != idA)
                lstDoublons.add(id)
            if (id != idA)
                lst.add(id)
        }
        if (lstDoublons.isNotEmpty()) {
            idA = lstDoublons[0]
            lstDoublA.add(idA)
            val lTemp = lstLiensA.toMutableList()
            lstLiensA.clear()
            mapIDs[idA]!!.forEach { n ->
                if (!lTemp.contains(n))
                    lstLiensA.add(n)
            }
        }
        else
            break
    }

    idA = lstAngles[1]
    lstLiensA.clear()
    lstLiensA.addAll(mapIDs[idA]!!)
    var lstDoublB = mutableListOf<Int>()

    while (true) {
        val lstLiensA1 = mutableListOf<Int>()
        lstLiensA.forEach {
            lstLiensA1.addAll(mapIDs[it]!!)
        }
        val lst = mutableListOf<Int>()
        val lstDoublons = mutableListOf<Int>()
        lstLiensA1.forEach { id ->
            if (lst.contains(id) && id != idA)
                lstDoublons.add(id)
            if (id != idA)
                lst.add(id)
        }
        if (lstDoublons.isNotEmpty()) {
            idA = lstDoublons[0]
            if (lstDoublA.contains(idA)) {
                rep = idA
                break
            }
            lstDoublB.add(idA)
            val lTemp = lstLiensA.toMutableList()
            lstLiensA.clear()
            mapIDs[idA]!!.forEach { n ->
                if (!lTemp.contains(n))
                    lstLiensA.add(n)
            }
        }
        else
            break
    }

    println("Prob_1 : $rep")
}


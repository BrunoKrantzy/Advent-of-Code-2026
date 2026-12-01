
fun main() {

    val inLines = readInput("input01_1")
    //val inLines = readInput("test01_1")

    val mapIDs = mutableMapOf<Int, Int>()

    inLines.forEach {
        val v = it.toInt()
        if (mapIDs[v] == null) {
            mapIDs[v] = 1
        }
        else
            mapIDs[v] = mapIDs[v]!! + 1
    }

    var lstIDsSorted = mapIDs.toList().sortedByDescending { (_, value) -> value}
    var v1 = lstIDsSorted[0].first
    var v2 = lstIDsSorted[1].first
    var v3 = lstIDsSorted[2].first
    print("Prob1 : ")
    println(v1 * v2 * v3)

    lstIDsSorted = mapIDs.toList().sortedBy { (_, value) -> value}
    v1 = lstIDsSorted[0].first
    v2 = lstIDsSorted[1].first
    v3 = lstIDsSorted[2].first
    print("Prob2 : ")
    println(v1 * v2 * v3)
}

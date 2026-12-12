
fun main() {
    //val inLines = readInput("test04_1")
    val inLines = readInput("input04_1")

    val allcodes = StringBuilder()
    var rep = 0

    fun isWidthOK(code: String, size: Int): Boolean {
        val indisCode = code.indices
        val groups = indisCode.groupBy { ind ->
            ind % size}

        for (group in groups.values) {
            val lstChars = mutableListOf<Char>()
            for (ix in group) {
                val c = code[ix]
                if (c != '?')
                    lstChars.add(c)
            }

            val distChars = lstChars.distinct()
            if (distChars.size > 1)
                return false
        }
        return true
    }

    inLines.forEach { code ->
        allcodes.append(code)
        // trouver size produisant des groupes ne contenant qu'un seul caractère distinct
        for (size in 1 .. code.length) {
            val isOK = isWidthOK(code, size)
            if (isOK) {
                rep += size
                break
            }
        }
    }
    println("Prob_1 : $rep")

    rep = 0
    for (i in 1 .. allcodes.length) {
        val isOK = isWidthOK(allcodes.toString(), i)
        if (isOK) {
            rep += i
            break
        }
    }
    println("Prob_2 : $rep")
}

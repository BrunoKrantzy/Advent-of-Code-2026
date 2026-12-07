
fun main() {

    val inLines = readInput("input05_1")
    //val inLines = readInput("test05_1")

    var display = 0
    val setNumbers = mutableSetOf<Int>()

    val lstCodes = inLines[0].split(" ").toMutableList()
    lstCodes.add(lstCodes[0])
    lstCodes.add(lstCodes[1])

    val lstSecondaire = mutableListOf<String>()

    fun associe(c1:String, c2:String, c3:String) : MutableList<String> {
        val liste = mutableListOf<String>()
        liste.add("$c1")
        liste.add("$c1 $c1")
        liste.add("$c1 $c1 $c1")

        liste.add("$c1 $c2")
        liste.add("$c2 $c1")

        liste.add("$c1 $c1 $c2")
        liste.add("$c1 $c2 $c1")
        liste.add("$c2 $c1 $c1")

        liste.add("$c1 $c2 $c2")
        liste.add("$c2 $c2 $c1")
        liste.add("$c2 $c1 $c2")

        liste.add("$c1 $c2 $c3")
        liste.add("$c1 $c3 $c2")
        liste.add("$c2 $c1 $c3")
        liste.add("$c2 $c3 $c1")
        liste.add("$c3 $c2 $c1")
        liste.add("$c3 $c1 $c2")

        return liste
    }

    for (i in 0 until lstCodes.size) {
        val c1 = lstCodes[i]
        var c2 = ""
        var c3 = ""
        for (j in i+1 until lstCodes.size) {
            c2 = lstCodes[j]
            for (k in j+1 until lstCodes.size) {
                c3 = lstCodes[k]
                lstSecondaire.addAll(associe(c1, c2, c3))
            }
        }
    }

    fun appends(display:Int, digit:Int) : Int {
        var v = display.toString()
        v += digit.toString()
        return v.toInt()
    }

    fun mult(display:Int, digit:Int) : Int {
        var v = display
        v *= digit
        return v
    }

    fun div(display:Int, digit:Int) : Int {
        var v = display
        v /= digit
        return v
    }

    fun aTb(display:Int, dig1:Int, dig2:Int) : Int {
        val v = display.toString()
        var vRet = ""
        val d1 = dig1.toString()
        val d2 = dig2.toString()
        vRet = v.replace(d1, d2)
        return vRet.toInt()
    }

    fun oct(display:Int) : Int {
        val vRet = display.toString(8)
        return vRet.toInt()
    }

    fun bksp(display:Int) : Int {
        var vRet = display.toString()
        if (vRet.length == 1)
            vRet = "0"
        else
            vRet = vRet.substring(0, vRet.length - 1)

        return vRet.toInt()
    }

    fun trtCodes(liste: List<String>) {
        liste.forEach { button ->
            if (button == "[bksp]")
                display = bksp(display)
            else if (button == "[oct]")
                display = oct(display)
            else if (button.contains("*")) {
                val v = button.substring(button.indexOf("*")+1, button.indexOf("]"))
                display = mult(display, v.toInt())
            }
            else if (button.contains("/")) {
                val v = button.substring(button.indexOf("/")+1, button.indexOf("]"))
                display = div(display, v.toInt())
            }
            else if (button.contains("->")) {
                val v1 = button.substring(button.indexOf("[")+1, button.indexOf("->")).toInt()
                val v2 = button.substring(button.indexOf(">")+1, button.indexOf("]")).toInt()
                display = aTb(display, v1, v2)
            }
            else {
                val v = button.substring(button.indexOf("[")+1, button.indexOf("]")).toInt()
                display = appends(display, v)
            }
        }
        setNumbers.add(display)
        display = 0
    }

    lstSecondaire.forEach { line ->
        val setSecondaire = line.split(" ")
        trtCodes(setSecondaire)
    }

    println(setNumbers.sum())
}

// 23691

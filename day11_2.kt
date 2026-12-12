
fun main() {

    //val inLines = readInput("input11_1")
    val inLines = readInput("test11_1")

    var cp = 0
    for (i in -2026 .. 2026) {
        var acc = i.toLong()

        for (line in inLines) {
            var regOK = false
            var vAcc = 0L
            var tOpe = ""
            var tCond = ""
            var vTest = 0L

            // acc = 2109 - acc if acc > 1055
            var regex = "acc = ((-)*\\d+) ([+\\-]) acc if acc ([<>]) (-*\\d+)".toRegex()
            var match = regex.find(line)
            if (match != null) {
                regOK = true
                vAcc = match.groupValues[1].toLong()
                tOpe = match.groupValues[3]
                tCond = match.groupValues[4]
                vTest = match.groupValues[5].toLong()

                if (tCond == ">") {
                    if (acc > vTest) {
                        if (tOpe == "+")
                            acc = (vAcc + acc)
                        else
                            acc = (vAcc - acc)
                    }
                }
                else {
                    if (acc < vTest) {
                        if (tOpe == "+")
                            acc = (vAcc + acc)
                        else
                            acc = (vAcc - acc)
                    }
                }

                continue
            }

            // acc = acc + 48 if acc < 460
            regex = "acc = acc ([+\\-]) ((-)*\\d+) if acc ([<>]) (-*\\d+)".toRegex()
            match = regex.find(line)
            if (match != null) {
                regOK = true
                tOpe = match.groupValues[1]
                vAcc = match.groupValues[2].toLong()
                tCond = match.groupValues[4]
                vTest = match.groupValues[5].toLong()

                if (tCond == ">") {
                    if (acc > vTest) {
                        if (tOpe == "+")
                            acc = (acc + vAcc)
                        else
                            acc = (acc - vAcc)
                    }
                }
                else {
                    if (acc < vTest) {
                        if (tOpe == "+")
                            acc = (acc + vAcc)
                        else
                            acc = (acc - vAcc)
                    }
                }

                continue
            }

            // acc = 3937 - acc
            regex = "acc = (-*\\d+) ([+-]) acc".toRegex()
            match = regex.find(line)
            if (match != null) {
                regOK = true
                vAcc = match.groupValues[1].toLong()
                tOpe = match.groupValues[2]

                if (tOpe == "+")
                    acc = (vAcc + acc)
                else
                    acc = (vAcc - acc)

                continue
            }

            // acc = acc - -56
            regex = "acc = acc ([+-]) (-*\\d+)".toRegex()
            match = regex.find(line)
            if (match != null) {
                regOK = true
                tOpe = match.groupValues[1]
                vTest = match.groupValues[2].toLong()

                if (tOpe == "+")
                    acc = (acc + vTest)
                else
                    acc = (acc - vTest)

                continue
            }
        }

        if (acc == 2026L)
            cp++
    }

    println(cp)
}

// 111735568

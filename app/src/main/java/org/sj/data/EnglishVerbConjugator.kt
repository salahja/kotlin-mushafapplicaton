package org.sj.data



import database.entity.VerbsQuranEntity
import org.sj.verbConjugation.Amr
import org.sj.verbConjugation.FaelMafool
import org.sj.verbConjugation.MadhiMudharay
import org.sj.verbConjugation.NahiAmr
// TODO: Press Alt+Enter on VerbsQuranRow if it's in another package (e.g., com.example.mushafconsolidated.Entities.VerbsQuranRow)

class EnglishVerbConjugator(row: VerbsQuranEntity) {

    private val base: String
    private val thirdPerson: String
    private var past: String = row.past?.trim().orEmpty()
    private var activePart: String = row.activepart?.trim().orEmpty()
    private var passPart: String = row.passpart?.trim().orEmpty()

    init {
        val primary = (row.meaning ?: "")
            .split(',', ';', '/')[0]
            .replace(Regex("\\s*\\([^)]*\\)"), "")
            .trim()
            .removePrefix("to ")
            .removePrefix("To ")
            .removePrefix("to ")
            .trim()

        base = primary
        thirdPerson = deriveThirdPerson(primary)

        past = row.past?.trim().orEmpty().ifBlank { deriveRegularPast(primary) }
        activePart = row.activepart?.trim().orEmpty().ifBlank { deriveGerund(primary).lowercase() }
        passPart = row.passpart?.trim().orEmpty()
    }

    private fun deriveRegularPast(phrase: String): String {
        if (phrase.isBlank()) return ""
        val parts = phrase.split(" ", limit = 2)
        val head = parts[0].lowercase()
        val tail = if (parts.size > 1) " ${parts[1]}" else ""
        val pastHead = when {
            head == "be" -> "was"
            head.endsWith("e") -> head + "d"
            head.endsWith("y") && head.length > 1 && head[head.length - 2] !in "aeiou" ->
                head.dropLast(1) + "ied"
            else -> head + "ed"
        }
        return pastHead + tail
    }

    private data class PronounMeta(
        val subject: String,
        val wasWere: String,
        val isAreAm: String,
        val isThirdSing: Boolean
    )

    private val pronounMap = mapOf(
        "hua"     to PronounMeta("He", "was", "is", true),
        "huma"    to PronounMeta("They (2, m)", "were", "are", false),
        "hum"     to PronounMeta("They (m)", "were", "are", false),
        "hia"     to PronounMeta("She", "was", "is", true),
        "humaf"   to PronounMeta("They (2, f)", "were", "are", false),
        "hunna"   to PronounMeta("They (f)", "were", "are", false),
        "anta"    to PronounMeta("You (m)", "were", "are", false),
        "antuma"  to PronounMeta("You (2, m)", "were", "are", false),
        "antum"   to PronounMeta("You (pl, m)", "were", "are", false),
        "anti"    to PronounMeta("You (f)", "were", "are", false),
        "antumaf" to PronounMeta("You (2, f)", "were", "are", false),
        "antunna" to PronounMeta("You (pl, f)", "were", "are", false),
        "ana"     to PronounMeta("I", "was", "am", false),
        "nahnu"   to PronounMeta("We", "were", "are", false)
    )

    fun buildAll(): EnglishConjugationResult {
        val madhiActive = buildTenseTable { k, m ->
            if (k == "hua" || k == "hia" || k == "ana") "${m.subject} $past"
            else "${m.subject} ${past.replaceFirst("was ", "were ")}"
        }
        val madhiPassive = buildTenseTable { _, m -> "${m.subject} ${m.wasWere} $passPart" }
        val mudharayActive = buildTenseTable { _, m ->
            when {
                base.startsWith("be ") -> "${m.subject} ${m.isAreAm} ${base.removePrefix("be ")}"
                base == "be" -> "${m.subject} ${m.isAreAm}"
                m.isThirdSing -> "${m.subject} $thirdPerson"
                else -> "${m.subject} $base"
            }
        }
        val mudharayPassive = buildTenseTable { _, m -> "${m.subject} ${m.isAreAm} $passPart" }

        val amr = Amr().apply {
            val cmd = base.replaceFirstChar { it.uppercase() }
            anta = "$cmd! (you, m)"
            antuma = "$cmd! (you 2, m)"
            antum = "$cmd! (you all, m)"
            anti = "$cmd! (you, f)"
            antumaf = "$cmd! (you 2, f)"
            antunna = "$cmd! (you all, f)"
        }

        val nahiAmr = NahiAmr().apply {
            anta = "Do not $base (you, m)"
            antuma = "Do not $base (you 2, m)"
            antum = "Do not $base (you all, m)"
            anti = "Do not $base (you, f)"
            antumaf = "Do not $base (you 2, f)"
            antunna = "Do not $base (you all, f)"
        }

        val fael = buildParticipleTable(isPassive = false)
        val mafool = buildParticipleTable(isPassive = true)

        val zarfText = "Time/place of $activePart"
        val alaText = "Means/tool of $activePart"

        val summary = EnglishSarfSummary(
            madhi = "He $past",
            mudharay = if (base.startsWith("be ")) "He is ${base.removePrefix("be ")}" else "He $thirdPerson",
            madhiMajhool = "He was $passPart",
            mudharayMajhool = "He is $passPart",
            amr = "${base.replaceFirstChar { it.uppercase() }}!",
            nahiAmr = "Do not $base!",
            ismFael = "One who $thirdPerson",
            ismMafool = "One who is $passPart",
            ismZarf = zarfText,
            ismAla = alaText,
            masdar = "${deriveGerund(base)} (to $base)"
        )

        return EnglishConjugationResult(
            summary = summary,
            madhiMudharayList = listOf(madhiActive, madhiPassive, mudharayActive, mudharayPassive),
            amrList = listOf(amr),
            nahiAmrList = listOf(nahiAmr),
            ismFaelMafoolList = listOf(fael, mafool),
            ismZarf = zarfText,
            ismAla = alaText
        )
    }

    private fun buildTenseTable(generator: (String, PronounMeta) -> String): MadhiMudharay {
        return MadhiMudharay().apply {
            hua = generator("hua", pronounMap["hua"]!!)
            huma = generator("huma", pronounMap["huma"]!!)
            hum = generator("hum", pronounMap["hum"]!!)
            hia = generator("hia", pronounMap["hia"]!!)
            humaf = generator("humaf", pronounMap["humaf"]!!)
            hunna = generator("hunna", pronounMap["hunna"]!!)
            anta = generator("anta", pronounMap["anta"]!!)
            antuma = generator("antuma", pronounMap["antuma"]!!)
            antum = generator("antum", pronounMap["antum"]!!)
            anti = generator("anti", pronounMap["anti"]!!)
            antumaf = generator("antumaf", pronounMap["antumaf"]!!)
            antunna = generator("antunna", pronounMap["antunna"]!!)
            ana = generator("ana", pronounMap["ana"]!!)
            nahnu = generator("nahnu", pronounMap["nahnu"]!!)
        }
    }

    private fun buildParticipleTable(isPassive: Boolean): FaelMafool {
        val sinM = if (isPassive) "One who is $passPart (m)" else "One who $thirdPerson (m)"
        val dualM = if (isPassive) "Two who are $passPart (m)" else "Two who $base (m)"
        val plurM = if (isPassive) "Those who are $passPart (m)" else "Those who $base (m)"
        val sinF = if (isPassive) "One who is $passPart (f)" else "One who $thirdPerson (f)"
        val dualF = if (isPassive) "Two who are $passPart (f)" else "Two who $base (f)"
        val plurF = if (isPassive) "Those who are $passPart (f)" else "Those who $base (f)"

        return FaelMafool().apply {
            nomsinM = sinM; accsinM = sinM; gensinM = sinM
            nomdualM = dualM; accdualM = dualM; gendualM = dualM
            nomplurarM = plurM; accplurarlM = plurM; genplurarM = plurM
            nomsinF = sinF; accsinF = sinF; gensinF = sinF
            nomdualF = dualF; accdualF = dualF; gendualF = dualF
            nomplurarF = plurF; accplurarlF = plurF; genplurarF = plurF
        }
    }

    private fun deriveThirdPerson(phrase: String): String {
        val parts = phrase.split(" ", limit = 2)
        val head = parts[0].lowercase()
        val tail = if (parts.size > 1) " ${parts[1]}" else ""

        val inflectedHead = when {
            head == "be" -> "is"
            head == "have" -> "has"
            head == "do" -> "does"
            head == "go" -> "goes"
            head.endsWith("y") && head.length > 1 && head[head.length - 2] !in "aeiou" ->
                head.dropLast(1) + "ies"
            head.endsWith("s") || head.endsWith("sh") || head.endsWith("ch") ||
                    head.endsWith("x") || head.endsWith("z") || head.endsWith("o") ->
                head + "es"
            else -> head + "s"
        }
        return inflectedHead + tail
    }

    private fun deriveGerund(phrase: String): String {
        val parts = phrase.split(" ", limit = 2)
        val head = parts[0].lowercase()
        val tail = if (parts.size > 1) " ${parts[1]}" else ""

        val gerundHead = when {
            head == "be" -> "being"
            head == "see" -> "seeing"
            head == "flee" -> "fleeing"
            head.endsWith("ie") -> head.dropLast(2) + "ying"
            head.endsWith("e") && !head.endsWith("ee") -> head.dropLast(1) + "ing"
            head.length in 3..4 &&
                    head.last() !in "aeiouwxy" &&
                    head[head.length - 2] in "aeiou" &&
                    head[head.length - 3] !in "aeiou" ->
                head + head.last() + "ing"
            else -> head + "ing"
        }
        return (gerundHead + tail).replaceFirstChar { it.uppercase() }
    }


}
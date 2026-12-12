package org.sj.data

object QuranVerbPatternMapper {

    /**
     * Converts your Mujarrad bab/wazan ("1".."6" or "nasara", "daraba", etc.)
     * to the thulathibab code stored in verbsquran ("N", "Z", "S", "F", "K", "H").
     */
    fun toThulathiBab(wazan: String?): String {
        return when (wazan?.trim()?.lowercase()) {
            "1", "nasara", "نصر" -> "N"
            "2", "daraba", "ضرب" -> "Z" // Your table uses Z for Daraba (e.g., أَبَى / أَتَى)
            "3", "samia", "سمع"  -> "S"
            "4", "fataha", "فتح" -> "F"
            "5", "karuma", "كرم" -> "K"
            "6", "hasiba", "حسب" -> "H"
            else -> wazan?.uppercase() ?: ""
        }
    }

    /**
     * Maps verbsquran form integer (0..9) to Arabic bab/form name.
     */
    fun getFormLabel(form: Int): String = when (form) {
        0 -> "Mujarrad (Form I)"
        1 -> "If'al (Form IV)"
        2 -> "Taf'il (Form II)"
        3 -> "Mufa'alah (Form III)"
        4 -> "Infi'al (Form VII)"
        5 -> "Ifti'al (Form VIII)"
        6 -> "If'ilal (Form IX)"
        7 -> "Tafa'ul (Form VI)"
        8 -> "Tafa''ul (Form V)"
        9 -> "Istif'al (Form X)"
        else -> ""
    }
}
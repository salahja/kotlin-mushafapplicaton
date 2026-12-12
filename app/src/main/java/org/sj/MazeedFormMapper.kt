package org.sj



object MazeedFormMapper {

    /**
     * Converts Quranic Corpus Roman numerals ("II".."X"), Arabic Bab names,
     * or numeric strings ("1".."9") into your verbsquran `form` column (1..9).
     *
     * Mapping:
     *  1 = If'al (II / أَفْعَلَ)
     *  2 = Taf'eel (III / فَعَّلَ)
     *  3 = Mufa'ala (IV / فَاعَلَ)
     *  4 = Infi'al (V / انْفَعَلَ)
     *  5 = Ifti'al (VI / افْتَعَلَ)
     *  6 = (unused)
     *  7 = Tafa'ul (VII / تَفَاعَلَ)
     *  8 = Tafa''ul (VIII / تَفَعَّلَ)
     *  9 = Istif'al (IX / X / اسْتَفْعَلَ)
     */
    fun toVerbsQuranForm(formulaOrRoman: String?): Int {
        val key = formulaOrRoman?.trim()?.uppercase().orEmpty()
        return when {
            key == "II" || key == "1" || key.contains("IFAAL") || key.contains("IF'AL") || key.contains("أَفْعَل") -> 1
            key == "III" || key == "2" || key.contains("TAFEEL") || key.contains("TAF'IL") || key.contains("فَعَّل") -> 2
            key == "IV" || key == "3" || key.contains("MUFALA") || key.contains("MUFA'ALA") || key.contains("فَاعَل") -> 3
            key == "V" || key == "4" || key.contains("INFIAAL") || key.contains("INFI'AL") || key.contains("انْفَعَل") -> 4
            key == "VI" || key == "5" || key.contains("IFTIAAL") || key.contains("IFTI'AL") || key.contains("افْتَعَل") -> 5
            key == "VII" || key == "7" || key.contains("TAFAAUL") || key.contains("TAFA'UL") || key.contains("تَفَاعَل") -> 7
            key == "VIII" || key == "8" || key.contains("TAFF'AAUL") || key.contains("TAFA''UL") || key.contains("تَفَعُّل") || key.contains("تَفَعَّل") -> 8
            key == "IX" || key == "X" || key == "9" || key.contains("ISTIF") || key.contains("اسْتَفْعَل") -> 9
            else -> 0
        }
    }

    /**
     * Generates the classical Arabic Masdar for Mazeed forms 1..9 from a 3-letter root
     * if `VerbsQuranEntity.masdar` is blank for Mazeed rows.
     */
    fun deriveMazeedArabicMasdar(root: String, form: Int): String {
        val r = root.replace("\\s+".toRegex(), "")
        if (r.length != 3) return ""
        val f = r[0]
        val a = r[1]
        val l = r[2]
        return when (form) {
            1 -> "إِ${f}ْ${a}َا${l}ٌ"        // إِفْعَالٌ
            2 -> "تَ${f}ْ${a}ِي${l}ٌ"        // تَفْعِيلٌ
            3 -> "مُ${f}َا${a}َ${l}َةٌ"      // مُفَاعَلَةٌ
            4 -> "اِنْ${f}ِ${a}َا${l}ٌ"      // انْفِعَالٌ
            5 -> "اِ${f}ْتِ${a}َا${l}ٌ"      // افْتِعَالٌ
            7 -> "تَ${f}َا${a}ُ${l}ٌ"        // تَفَاعُلٌ
            8 -> "تَ${f}َ${a}ُّ${l}ٌ"        // تَفَعُّلٌ
            9 -> "اِسْتِ${f}ْ${a}َا${l}ٌ"    // اسْتِفْعَالٌ
            else -> ""
        }
    }


    fun romanToFormIndex(romanOrCode: String?): Int {
        return when (romanOrCode?.trim()?.uppercase()) {
            "I", "0"         -> 0 // Mujarrad
            "II", "1"        -> 1 // If'al (أَفْعَلَ)
            "III", "2"       -> 2 // Taf'il (فَعَّلَ)
            "IV", "3"        -> 3 // Mufa'alah (فَاعَلَ)
            "V", "4"         -> 4 // Infi'al (انْفَعَلَ)
            "VI", "5"        -> 5 // Ifti'al (افْتَعَلَ)
            // 6 = unused/nothing in your list
            "VII", "7"       -> 7 // Tafa'ul (تَفَاعَلَ)
            "VIII", "8"      -> 8 // Tafa''ul (تَفَعَّلَ)
            "IX", "X", "9"   -> 9 // Istif'al (اسْتَفْعَلَ)
            else             -> 0
        }
    }

    /**
     * Optional: Returns your human-readable Bab label for a given form index (1..9).
     */
    fun formIndexToBabName(formIndex: Int): String {
        return when (formIndex) {
            1 -> "IF'AL (أَفْعَلَ)"
            2 -> "TAF'EEL (فَعَّلَ)"
            3 -> "MUFA'ALA (فَاعَلَ)"
            4 -> "INFI'AL (انْفَعَلَ)"
            5 -> "IFTI'AL (افْتَعَلَ)"
            7 -> "TAFA'UL (تَفَاعَلَ)"
            8 -> "TAFA''UL (تَفَعُّل)"
            9 -> "ISTIF'AL (اسْتَفْعَلَ)"
            else -> ""
        }
    }









}
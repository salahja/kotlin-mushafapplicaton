package org.sj.data

import org.sj.verbConjugation.Amr
import org.sj.verbConjugation.FaelMafool
import org.sj.verbConjugation.MadhiMudharay
import org.sj.verbConjugation.NahiAmr

/**
 * Parallel English structures mirroring MujarradResult / MazeedResult.
 */
data class EnglishConjugationResult(
    val summary: EnglishSarfSummary,
    val madhiMudharayList: List<MadhiMudharay>, // [0]=Past Act, [1]=Past Pass, [2]=Pres Act, [3]=Pres Pass
    val amrList: List<Amr>,
    val nahiAmrList: List<NahiAmr>,
    val ismFaelMafoolList: List<FaelMafool>,     // [0]=Ism Fael, [1]=Ism Mafool
    val ismZarf: String,
    val ismAla: String
)
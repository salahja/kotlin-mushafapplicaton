package org.sj.verbConjugation.util

import com.example.utility.QuranGrammarApplication
import database.VerbDatabaseUtils
import org.sj.verbConjugation.trilateral.augmented.AugmentedTrilateralRoot
import org.sj.verbConjugation.trilateral.unaugmented.UnaugmentedTrilateralRoot
import java.util.LinkedList





class SarfDictionaryAmended private constructor() {


    fun getAugmentedTrilateralRoot(rootText: String): AugmentedTrilateralRoot? {
        val c1 = rootText[0]
        val c2 = rootText[1]
        val c3 = rootText[2]
        val roots: MutableList<String> = LinkedList()
        val augroot = AugmentedTrilateralRoot()
        //  AugmentedTrilateralRootTree augmentedRootsTree = DatabaseManager.getInstance().getAugmentedTrilateralRootTree(c1);
        val utils = VerbDatabaseUtils(QuranGrammarApplication.context)

        //  final ArrayList<VerbsTriMazeedDictEntity> triVerbMazeed = utils.getTriVerbMazeed(rootText);
        for (root in utils.getMazeedRoot(rootText)) {
            roots.add(root.root)
            augroot.c1 = root.root[0]
            augroot.c2 = root.root[1]
            augroot.c3 = root.root[2]
            augroot.form = root.form
            augroot.babname = root.babname
            augroot.verbtype = root.verbtype
            return augroot
        }
        return null
    }

    fun getAugmentedTrilateralRoot(rootText: String, formula: String): AugmentedTrilateralRoot? {
        val c1 = rootText[0]
        val c2 = rootText[1]
        val c3 = rootText[2]
        val roots: MutableList<String> = LinkedList()
        val augroot = AugmentedTrilateralRoot()
        //  AugmentedTrilateralRootTree augmentedRootsTree = DatabaseManager.getInstance().getAugmentedTrilateralRootTree(c1);
        val utils = VerbDatabaseUtils(QuranGrammarApplication.context)
        val triVerbMazeed = utils.getMazeedRoot(rootText)
            // val   viewmodel = ViewModelProvider.AndroidViewModelFactory(QuranGrammarApplication.context!! as Application).create(VerbModel::class.java)
       // val myViewModel3 = ViewModelProvider(viewLifecycleOwner).get(VerbModel::class.java)
      //  val viewmodel: VerbModel by viewModels()
        //val myViewModel5 by viewModels<VerbModel>()
      /*  viewmodel.getMazeedRoot(rootText).observe(Requireac,Observer){


        }*/
        //val mazeedRoot = verbmodel.getMazeedRoot(rootText)
        for (root in triVerbMazeed) {
            if (root.form == formula) {
                roots.add(root.root)
                augroot.c1 = root.root[0]
                augroot.c2 = root.root[1]
                augroot.c3 = root.root[2]
                augroot.form = root.form
                augroot.babname = root.babname
                augroot.verbtype = root.verbtype
                //   return augroot;
            }
        }
        if (augroot.babname == null && triVerbMazeed.isNotEmpty()) {
            roots.add(triVerbMazeed[0].root)
            augroot.c1 = triVerbMazeed[0].root[0]
            augroot.c2 = triVerbMazeed[0].root[1]
            augroot.c3 = triVerbMazeed[0].root[2]
            augroot.form = triVerbMazeed[0].form
            augroot.babname = triVerbMazeed[0].babname
            augroot.verbtype = triVerbMazeed[0].verbtype
        }
        return if (augroot.babname != null) {
            augroot
        } else null
    }



    fun getUnaugmentedTrilateralRoots(rootText: String): UnaugmentedTrilateralRoot {
        val utils = VerbDatabaseUtils(QuranGrammarApplication.context)
        val trimujarrad = utils.getMujarradVerbs(rootText)
        val unaugmentedTrilateralRoot = UnaugmentedTrilateralRoot()
        if (rootText.length >= 3) {
            unaugmentedTrilateralRoot.c1 = rootText[0]
            unaugmentedTrilateralRoot.c2 = rootText[1]
            unaugmentedTrilateralRoot.c3 = rootText[2]
        }
        if (!trimujarrad.isNullOrEmpty() && trimujarrad[0] != null) {
            val tri = trimujarrad[0]!!
            if (tri.root.length >= 3) {
                unaugmentedTrilateralRoot.c1 = tri.root[0]
                unaugmentedTrilateralRoot.c2 = tri.root[1]
                unaugmentedTrilateralRoot.c3 = tri.root[2]
            }
            unaugmentedTrilateralRoot.conjugation = tri.bab ?: "1"
            unaugmentedTrilateralRoot.conjugationname = tri.babname
            unaugmentedTrilateralRoot.verbtype = tri.verbtype
            unaugmentedTrilateralRoot.verb = tri.verb
            unaugmentedTrilateralRoot.rulename = tri.kovname
        } else {
            unaugmentedTrilateralRoot.conjugation = "1"
        }
        return unaugmentedTrilateralRoot
    }

    fun getUnaugmentedTrilateralRoots(
        rootText: String,
        formula: String
    ): UnaugmentedTrilateralRoot {
        val utils = VerbDatabaseUtils(QuranGrammarApplication.context)
        val trimujarrad = utils.getMujarradVerbs(rootText)
        val unaugmentedTrilateralRoot = UnaugmentedTrilateralRoot()
        if (rootText.length >= 3) {
            unaugmentedTrilateralRoot.c1 = rootText[0]
            unaugmentedTrilateralRoot.c2 = rootText[1]
            unaugmentedTrilateralRoot.c3 = rootText[2]
        }

        if (!trimujarrad.isNullOrEmpty()) {
            for (tri in trimujarrad) {
                if (tri != null && tri.bab == formula) {
                    if (tri.root.length >= 3) {
                        unaugmentedTrilateralRoot.c1 = tri.root[0]
                        unaugmentedTrilateralRoot.c2 = tri.root[1]
                        unaugmentedTrilateralRoot.c3 = tri.root[2]
                    }
                    unaugmentedTrilateralRoot.conjugation = tri.bab ?: "1"
                    unaugmentedTrilateralRoot.conjugationname = tri.babname
                    unaugmentedTrilateralRoot.verbtype = tri.verbtype
                    unaugmentedTrilateralRoot.verb = tri.verb
                }
            }
            if (unaugmentedTrilateralRoot.conjugation == null && trimujarrad[0] != null) {
                val tri = trimujarrad[0]!!
                if (tri.root.length >= 3) {
                    unaugmentedTrilateralRoot.c1 = tri.root[0]
                    unaugmentedTrilateralRoot.c2 = tri.root[1]
                    unaugmentedTrilateralRoot.c3 = tri.root[2]
                }
                unaugmentedTrilateralRoot.conjugation = tri.bab ?: "1"
                unaugmentedTrilateralRoot.conjugationname = tri.babname
                unaugmentedTrilateralRoot.verbtype = tri.verbtype
                unaugmentedTrilateralRoot.verb = tri.verb
            }
        }
        if (unaugmentedTrilateralRoot.conjugation == null) {
            unaugmentedTrilateralRoot.conjugation = if (!formula.isNullOrEmpty()) formula else "1"
        }
        return unaugmentedTrilateralRoot
    }

    companion object {
        val instance = SarfDictionaryAmended()
    }
}
package database

import android.content.Context
import com.example.mushafconsolidated.Utils
import database.Dao.VerbsQuranDao
import database.entity.MazeedEntity
import database.entity.MujarradVerbs
import database.entity.QuranVerbsEntity
import database.entity.VerbsQuranEntity
import database.entity.kov

class VerbDatabaseUtils(context: Context?) {
    init {

        database = VerbDatabase.getInstance(context)!!
    }

  val kov: ArrayList<kov?>?
        get() = database.kovDao()!!.rules as ArrayList<kov?>?

/*    fun getQuranVerbsbyFrequency(sort: Int): ArrayList<QuranVerbsEntity?>? {
        return database.QuranVerbsDao()!!.getverbsbyFrequency(sort) as ArrayList<QuranVerbsEntity?>?
    }

    val quranicVerbsMazeed: ArrayList<QuranicVerbsEntity?>?
        get() = database.QuranicVerbsDao()!!.getverbsMazeed() as ArrayList<QuranicVerbsEntity?>?
    val quranicVerbsbyForm: ArrayList<QuranicVerbsEntity?>?
        get() = database.QuranicVerbsDao()!!.getverbsbyForm() as ArrayList<QuranicVerbsEntity?>?

    fun updateTrimRoots(nroot: String?, id: Int): Int {
        return database.QuranicVerbsDao()!!.updadateRoots(nroot, id)
    }

    fun updateThulathibab(nroot: String?, id: Int): Int {
        return database.QuranicVerbsDao()!!
            .updadateThulathibab(nroot, id)
    }*/


    fun getMazeedRoot(root: String?): ArrayList<MazeedEntity> {
        return database.mazeedDao()!!.getMazeedRoot(root) as ArrayList<MazeedEntity>
    }
  fun getMujarradVerbs(root: String?): ArrayList<MujarradVerbs?>? {
        return database.mujarradDao()!!.getverbTri(root) as ArrayList<MujarradVerbs?>?
    }
  fun getQuranicVerbMeaning(root:String ): List<QuranVerbsEntity> {
    return database.quranVerbDao().getqurnicVerb(root)
  }

  fun rootMeaningFilterByFrom(root:String,form:String ): List<QuranVerbsEntity> {
    return database.quranVerbDao().getqurnicVerbMeaning(root,form)
  }
       fun getRootMeaningParticples(root:String, form: Int, thulathibab:String ): List<VerbsQuranEntity> {
        return database.VerbsQuranDao().getVerbMeaning(root,form,thulathibab)
    }

    companion object {
        private lateinit var database: VerbDatabase
    }
}









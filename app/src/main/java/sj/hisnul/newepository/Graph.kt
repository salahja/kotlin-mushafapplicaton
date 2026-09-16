package sj.hisnul.newepository

import android.content.Context
import com.example.mushafconsolidated.QuranAppDatabase

object Graph {

    private var appContext: Context? = null

    val db: QuranAppDatabase
        get() = QuranAppDatabase.getInstance(appContext!!)!!

    val repository by lazy {


        NewRepository(

            namesDetailsDao= db.NamesDetailsDao(),
            TheNames= db.NamesDao(),


        )
    }

    fun provide(context: Context){
        appContext = context.applicationContext
    }

}
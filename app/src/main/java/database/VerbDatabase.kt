package database

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room.databaseBuilder
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import database.Dao.BuckwaterDao
import database.Dao.VerbsQuranDao
import database.Dao.kovDao
import database.Dao.mazeedDao
import database.Dao.mujarradDao
import database.Dao.quranVerbDao
import database.entity.BuckwaterEntitiy
import database.entity.MazeedEntity
import database.entity.MujarradVerbs
import database.entity.QuranVerbsEntity
import database.entity.VerbsQuranEntity
import database.entity.kov

@Database(
    entities = [MazeedEntity::class,
        MujarradVerbs::class,
        kov::class,
        BuckwaterEntitiy::class,
        QuranVerbsEntity::class,
        VerbsQuranEntity::class
      ],
    version = 2
)
abstract class VerbDatabase : RoomDatabase() {
    abstract fun BuckwaterDao(): BuckwaterDao
  //  abstract fun QuranVerbsDao(): QuranVerbsDao?

  //  abstract fun verbcorpusDao(): verbcorpusDao?
    abstract fun kovDao(): kovDao
    abstract fun mujarradDao(): mujarradDao
    abstract fun mazeedDao(): mazeedDao
    abstract fun quranVerbDao(): quranVerbDao
  abstract fun VerbsQuranDao(): VerbsQuranDao

    companion object {
        var verbDatabaseInstance: VerbDatabase? = null
        private val initialCallBack: Callback = object : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)

                //  new InitialAsyncTask(quranAppDatabaseInstance).execute();
            }
        }

        private fun buildDatabase(context: Context): VerbDatabase {
            return databaseBuilder(
                context.applicationContext,
                VerbDatabase::class.java, "v3-conjugator.db"
            )
                .createFromAsset("databases/v3-conjugator.db")
                .fallbackToDestructiveMigration()
             //   .fallbackToDestructiveMigrationFrom(3)
                .addCallback(initialCallBack)
                .allowMainThreadQueries()
                .build()
        }

        @Synchronized
        fun getInstance(context: Context?): VerbDatabase? {
            if (null == verbDatabaseInstance && context != null) {
                try {
                    verbDatabaseInstance = buildDatabase(context)
                    verbDatabaseInstance?.openHelper?.writableDatabase
                } catch (e: Exception) {
                    Log.e("VerbDatabase", "Database corruption in VerbDatabase, resetting", e)
                    try {
                        verbDatabaseInstance?.close()
                    } catch (_: Exception) {}
                    verbDatabaseInstance = null
                    context.applicationContext.deleteDatabase("v3-conjugator.db")
                    try {
                        verbDatabaseInstance = buildDatabase(context)
                        verbDatabaseInstance?.openHelper?.writableDatabase
                    } catch (e2: Exception) {
                        Log.e("VerbDatabase", "Failed to recreate VerbDatabase", e2)
                        verbDatabaseInstance = null
                    }
                }
            }
            return verbDatabaseInstance
        }
    }
}
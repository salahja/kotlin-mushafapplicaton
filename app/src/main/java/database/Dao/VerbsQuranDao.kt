package database.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import database.entity.MujarradVerbs
import database.entity.QuranVerbsEntity
import database.entity.VerbsQuranEntity

@Dao
interface VerbsQuranDao {



    // In your DAO interface:
    @Query("""
    SELECT id, verb, root, thulathibab, form, meaning,frequency, past, activepart, passpart ,masdar
    FROM verbsquran 
    WHERE root = :root 
      AND form = :form 
      AND  thulathibab = :thulathiBab
    LIMIT 1
""")
    fun getVerbMeaning(root: String, form: Int, thulathiBab: String): List<VerbsQuranEntity>


}
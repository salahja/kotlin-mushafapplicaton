package database.entity




import androidx.room.Entity
import androidx.room.PrimaryKey

 

@Entity(tableName = "verbsquran")
class VerbsQuranEntity(
    var verb: String?,
    var root: String?,
    var thulathibab: String?,
    var form: Int,
    var chaptername: String?,
    var frequency: Int,
    var meaning: String?,
    var past: String?,
    var activepart: String?,
    var passpart: String?,
    var masdar: String?,
    @PrimaryKey(autoGenerate = true) var id: Int
)
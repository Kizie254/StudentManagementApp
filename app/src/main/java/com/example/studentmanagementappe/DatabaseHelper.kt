import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "School.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("CREATE TABLE Students(Reg TEXT PRIMARY KEY, Name TEXT, Course TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase?, old: Int, new: Int) {
        db?.execSQL("DROP TABLE IF EXISTS Students")
        onCreate(db)
    }

    fun addData(name: String, reg: String, course: String): Long {
        val db = this.writableDatabase
        return db.insert("Students", null, ContentValues().apply {
            put("Name", name); put("Reg", reg); put("Course", course)
        })
    }

    fun viewData(): String {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM Students", null)
        var data = ""
        while (cursor.moveToNext()) {
            data += "Name: ${cursor.getString(1)}\nReg: ${cursor.getString(0)}\nCourse: ${cursor.getString(2)}\n\n"
        }
        cursor.close()
        return if (data.isEmpty()) "No Records Found" else data
    }

    fun updateData(name: String, reg: String, course: String): Int {
        val db = this.writableDatabase
        val cv = ContentValues().apply { put("Name", name); put("Course", course) }
        return db.update("Students", cv, "Reg=?", arrayOf(reg))
    }

    fun deleteData(reg: String): Int {
        val db = this.writableDatabase
        return db.delete("Students", "Reg=?", arrayOf(reg))
    }
    fun searchData(keyword: String): String {
        val db = this.readableDatabase
        // Searches for the keyword in Name, Reg, OR Course
        val cursor = db.rawQuery("SELECT * FROM Students WHERE Name LIKE ? OR Reg LIKE ? OR Course LIKE ?",
            arrayOf("%$keyword%", "%$keyword%", "%$keyword%"))

        var data = ""
        while (cursor.moveToNext()) {
            data += "Name: ${cursor.getString(1)}\nReg: ${cursor.getString(0)}\nCourse: ${cursor.getString(2)}\n\n"
        }
        cursor.close()
        return if (data.isEmpty()) "No matching records found" else data
    }

    fun deleteDataFlexible(keyword: String): Int {
        val db = this.writableDatabase
        // This deletes anyone who matches that info in any field
        return db.delete("Students", "Reg=? OR Name=? OR Course=?", arrayOf(keyword, keyword, keyword))
    }
}
package com.example.studentmanagementappe
import DatabaseHelper
import com.example.studentmanagementappe.R
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val db = DatabaseHelper(this)

        // Find our items on the screen
        val etName = findViewById<EditText>(R.id.etName)
        val etReg = findViewById<EditText>(R.id.etReg)
        val etCourse = findViewById<EditText>(R.id.etCourse)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // ADD BUTTON
        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            db.addData(etName.text.toString(), etReg.text.toString(), etCourse.text.toString())
            Toast.makeText(this, "Added!", Toast.LENGTH_SHORT).show()
        }

        // VIEW ALL / SEARCH BUTTON
        findViewById<Button>(R.id.btnView).setOnClickListener {
            val keyword = etReg.text.toString() // Or whichever box you want to use for searching

            if (keyword.isNotEmpty()) {
                // This acts as your Search now
                val searchResult = db.searchData(keyword)
                tvResult.text = searchResult
                Toast.makeText(this, "Search Results Shown", Toast.LENGTH_SHORT).show()
            } else {
                // This shows the full list if the boxes are empty
                tvResult.text = db.viewData()
                Toast.makeText(this, "Showing All Students", Toast.LENGTH_SHORT).show()
            }
        }

// DELETE BUTTON (Updated to be flexible)
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            val keyword = etReg.text.toString()
            if (keyword.isNotEmpty()) {
                val deletedRows = db.deleteDataFlexible(keyword)
                Toast.makeText(this, "Deleted $deletedRows records!", Toast.LENGTH_SHORT).show()
                tvResult.text = db.viewData() // Refresh the list
            }
        }
    }
}
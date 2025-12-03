/*
package com.phdcc.choreapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.phdcc.choreapp.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}*/
package com.phdcc.choreapp // Make sure this matches your project's package name

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.temporal.ChronoUnit
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Variable to hold the current count
    //private var count = 0

    // UI Components (Lateinit means they will be initialized later, in onCreate)
    private var prefFileName : String = "ChoreAppPrefs"
    private lateinit var countTextView: TextView
    private lateinit var saveButton: Button
    private lateinit var refreshButton: Button

    private lateinit var nextButton: Button

    private lateinit var dateTextView: TextView

    private lateinit var chore_person_1: EditText
    private lateinit var chore_person_2: EditText
    private lateinit var chore_person_3: EditText
    private lateinit var chore_person_4: EditText

    private lateinit var chore_person_1_number: EditText
    private lateinit var chore_person_2_number: EditText
    private lateinit var chore_person_3_number: EditText
    private lateinit var chore_person_4_number: EditText

    private lateinit var chore_button_1: Button
    private lateinit var chore_button_2: Button
    private lateinit var chore_button_3: Button
    private lateinit var chore_button_4: Button

    private lateinit var chore_desc: EditText

    private var nextday: Long = 0

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        var count = 0
        super.onCreate(savedInstanceState)
        // 1. Set the content view to the XML layout file
        setContentView(R.layout.activity_main)

        // 2. Link the variables to the actual views in the XML layout
        saveButton = findViewById(R.id.save_button)
        saveButton.setOnClickListener {
            SaveAll()
        }

        refreshButton = findViewById(R.id.refresh_button)
        refreshButton.setOnClickListener {
            LoadAll()
        }

        nextButton = findViewById(R.id.next_button)
        nextButton.setOnClickListener {
            Next()
        }

        dateTextView = findViewById(R.id.dateTextView)
        // 3. Set up the button click listener

        chore_person_1 = findViewById(R.id.chore_person_1)
        chore_person_2 = findViewById(R.id.chore_person_2)
        chore_person_3 = findViewById(R.id.chore_person_3)
        chore_person_4 = findViewById(R.id.chore_person_4)
        chore_person_1_number = findViewById(R.id.chore_person_1_number)
        chore_person_2_number = findViewById(R.id.chore_person_2_number)
        chore_person_3_number = findViewById(R.id.chore_person_3_number)
        chore_person_4_number = findViewById(R.id.chore_person_4_number)
        chore_desc= findViewById(R.id.chore_desc)

        chore_button_1 = findViewById(R.id.chore_button_1)
        chore_button_1.setOnClickListener {
            GetChore1(1)
        }
        chore_button_2 = findViewById(R.id.chore_button_2)
        chore_button_2.setOnClickListener {
            GetChore1(2)
        }
        chore_button_3 = findViewById(R.id.chore_button_3)
        chore_button_3.setOnClickListener {
            GetChore1(3)
        }
        chore_button_4 = findViewById(R.id.chore_button_4)
        chore_button_4.setOnClickListener {
            GetChore1(4)
        }

        // Initialize the display with the starting count (0)
        //count = loadCounterValue()
        //updateCountDisplay(count)
        displayCurrentDate()

        // save on focus change

//        chore_person_1.setOnFocusChangeListener { _, hasFocus ->
//            if (!hasFocus) {
//                SaveAll()
//            }
//        }

        LoadAll()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun SaveAll() {
        SaveUserInput(chore_person_1.text.toString(), textboxName = "chore_person_1")
        SaveUserInput(chore_person_2.text.toString(), textboxName = "chore_person_2")
        SaveUserInput(chore_person_3.text.toString(), textboxName = "chore_person_3")
        SaveUserInput(chore_person_4.text.toString(), textboxName = "chore_person_4")

        SaveUserInput(chore_person_1_number.text.toString(), textboxName = "chore_person_1_number")
        SaveUserInput(chore_person_2_number.text.toString(), textboxName = "chore_person_2_number")
        SaveUserInput(chore_person_3_number.text.toString(), textboxName = "chore_person_3_number")
        SaveUserInput(chore_person_4_number.text.toString(), textboxName = "chore_person_4_number")

        // get current date
        val currentDate: LocalDate = LocalDate.now()
        val formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.getDefault())
        val formattedDate = currentDate.format(formatter)
        SaveUserInput(formattedDate, textboxName = "chore_set_date")
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun Next()
    {
        nextday++
        LoadAll(nextday)

        // set the date
        var currDate = dateTextView.text
        val pattern = "EEEE, MMMM d, yyyy"
        val formatter = DateTimeFormatter.ofPattern(pattern, Locale.US)

        dateTextView.setText(incrementDateString(currDate as String, pattern, 1))

    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun incrementDateString(dateString: String, pattern: String, daysToAdd: Long = 1): String {
        val formatter = DateTimeFormatter.ofPattern(pattern, Locale.US)

        // Step 1: Parse the String into a LocalDate object
        val date = LocalDate.parse(dateString, formatter)

        // Step 2: Increment the date by the specified number of days
        val nextDay = date.plusDays(daysToAdd)

        // Step 3: Format the new LocalDate object back into the same String pattern
        return nextDay.format(formatter)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun LoadAll(next: Long? = null) {
        var daysElapsed: Long = 0
        if (next != null)  {
            daysElapsed = next
        } else {
            daysElapsed = daysPast()
        }
        val prev_chore_1 = loadUserInput("chore_person_1_number")

        //daysElapsed = 2
        if (daysElapsed > 0 && !prev_chore_1.isEmpty()) {
            // increment everyone
            var num = prev_chore_1.toLong()
            num = num + daysElapsed
            chore_person_1_number.setText((((num - 1 + 0) % 4) + 1).toString())
            chore_person_2_number.setText((((num - 1 + 1) % 4) + 1).toString())
            chore_person_3_number.setText((((num - 1 + 2) % 4) + 1).toString())
            chore_person_4_number.setText((((num - 1 + 3) % 4) + 1).toString())

        } else {

            if (!prev_chore_1.isEmpty()) {
                chore_person_1_number.setText(prev_chore_1)
                chore_person_2_number.setText((((prev_chore_1.toInt() - 1 + 1) % 4 ) + 1).toString())
                chore_person_3_number.setText((((prev_chore_1.toInt() - 1 + 2) % 4 ) + 1).toString())
                chore_person_4_number.setText((((prev_chore_1.toInt() - 1 + 3) % 4 ) + 1).toString())

            } else {
                chore_person_1_number.setText(loadUserInput("chore_person_1_number"))
                chore_person_2_number.setText(loadUserInput("chore_person_2_number"))
                chore_person_3_number.setText(loadUserInput("chore_person_3_number"))
                chore_person_4_number.setText(loadUserInput("chore_person_4_number"))
            }
        }

        chore_person_1.setText(loadUserInput("chore_person_1"))
        chore_person_2.setText(loadUserInput("chore_person_2"))
        chore_person_3.setText(loadUserInput("chore_person_3"))
        chore_person_4.setText(loadUserInput("chore_person_4"))

        //chore_person_1_number.setText(loadUserInput("chore_person_1_number"))
        //chore_person_2_number.setText(loadUserInput("chore_person_2_number"))
        //chore_person_3_number.setText(loadUserInput("chore_person_3_number"))
        //chore_person_4_number.setText(loadUserInput("chore_person_4_number"))


    }

    // Override the onPause method to handle saving
    override fun onPause() {
        super.onPause()
        SaveUserInput(chore_person_1.text.toString(), textboxName = "chore_person_1")
    }

    /**
     * Updates the text view with the current value of the 'count' variable.
     */
//    private fun updateCountDisplay(count: Int) {
//        countTextView.text = count.toString()
//        // 2. Save the new count to SharedPreferences
//        SaveCounter(count)
//    }

//    private fun SaveCounter(count: Int) {
//        val sharedPref = getSharedPreferences("MyCounterPrefs", MODE_PRIVATE)
//        with(sharedPref.edit()) {
//            putInt("counter_key", count)
//            apply() // Use apply() for asynchronous write (preferred)
//        }
//    }

    private fun SaveUserInput(mytext: String, textboxName: String) {
        val sharedPref = getSharedPreferences(prefFileName, MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString(textboxName, mytext)
            apply() // Use apply() for asynchronous write (preferred)
        }
    }

    private fun loadUserInput(textboxName: String): String {
        val sharedPref = getSharedPreferences(prefFileName, MODE_PRIVATE)
        // Use the non-null assertion or Elvis operator (?:) to ensure we return a non-nullable String
        return sharedPref.getString(textboxName, "") ?: ""
    }

//    private fun loadCounterValue(): Int {
//        // 1. Get the SharedPreferences file by name ("MyCounterPrefs")
//        val sharedPref = getSharedPreferences("MyCounterPrefs", MODE_PRIVATE)
//
//        // 2. Retrieve the integer using the key "counter_key"
//        //    The second argument (0) is the default value to return if the key is not found.
//        val savedCount = sharedPref.getInt("counter_key", 0)
//
//        return savedCount
//    }

    /**
     * Gets the current date, formats it, and updates the dateTextView.
     */
    @RequiresApi(Build.VERSION_CODES.O)
    private fun displayCurrentDate() {
        // 1. Get the current date
        val currentDate = LocalDate.now()

        // 2. Define the desired format
        // Example: "Tuesday, December 2, 2025"
        val formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy", Locale.getDefault())

        // 3. Format the date into a string
        val formattedDate = currentDate.format(formatter)

        // 4. Update the TextView
        dateTextView.text = formattedDate
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun daysPast() : Long {
        val setDateStr = loadUserInput("chore_set_date")
        if (setDateStr.isNullOrEmpty()) return 0

        val setDttm = parseMMSlashDDSlashYYYY(setDateStr)



        val currentDate = LocalDate.now()

        if (setDttm?.isBefore(currentDate) ?: false) {
            //println("The saved date is older than today.")
            val daysElapsed = ChronoUnit.DAYS.between(setDttm, currentDate)
            return daysElapsed
        }

        return 0

    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun parseMMSlashDDSlashYYYY(dateString: String): LocalDate? {
        // 1. Define the pattern that matches the input string
        val formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy")

        try {
            // 2. Use LocalDate.parse() with the formatter to convert the string
            return LocalDate.parse(dateString, formatter)
        } catch (e: DateTimeParseException) {
            // 3. Handle potential errors (e.g., input is "13/01/2025" or not a date)
            println("Error parsing date: ${e.message}")
            // Return null if parsing failed
            return null
        }
    }

    fun GetChore1(chore_number : Int) {

        val chore_number_str = when (chore_number) {
            1 -> chore_person_1_number.text.toString()
            2 -> chore_person_2_number.text.toString()
            3 -> chore_person_3_number.text.toString()
            4 -> chore_person_4_number.text.toString()
            else -> "Number out of range (1-4)" // Mandatory 'else' branch for completeness
        }



        if (!chore_number_str.isEmpty())
        {
            var chore_number: Int = chore_number_str.toInt()
            var chore_text = GetChoreText(chore_number)
            chore_desc.setText(chore_text)
        }
    }

    fun GetChoreText(chore_number: Int) : String {

        val result = when (chore_number) {
            1 -> """
        Side Table
        Put away food
        Wash Dishes
        """.trimIndent()
            2 -> """
        Unload dishwasher
        Load dishwasher
        Sweep Kitchen
        """.trimIndent()
            3 -> """
        Hay
        Water Bottles
        Get GP out of cage
        Feed GP
        """.trimIndent()
            4 -> """
        Clean cage
        Sweep GP room when they return to cage
        Take down GP fences
        """.trimIndent()
            else -> "Number out of range (1-4)"
        }
        return result

    }

}
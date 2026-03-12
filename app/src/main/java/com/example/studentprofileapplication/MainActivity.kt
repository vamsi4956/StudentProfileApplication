package com.example.studentprofile

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity - Main entry point of the Student Profile application
 *
 * This activity displays student information including:
 * - Profile Image
 * - Name
 * - Roll Number
 * - Course
 * - Email
 *
 * Features:
 * - Button click listener to show student details in a Toast message
 * - Custom background color
 * - String resources for text content
 *
 * @author Your Name
 * @version 1.0
 */
class MainActivity : AppCompatActivity() {

    // Declare UI components
    private lateinit var btnShowDetails: Button

    /**
     * onCreate - Called when the activity is first created
     * This is where we initialize our UI components and set up event listeners
     *
     * @param savedInstanceState Bundle containing the activity's previously saved state
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set the layout for this activity
        setContentView(R.layout.activity_main)

        // Initialize the button by finding it from the layout
        btnShowDetails = findViewById(R.id.btnShowDetails)

        // Set up click listener for the button
        // When clicked, it will display student details in a Toast message
        btnShowDetails.setOnClickListener {
            showStudentDetails()
        }
    }

    /**
     * showStudentDetails - Displays student information in a Toast message
     *
     * This method retrieves student information from string resources
     * and displays them in a formatted Toast notification
     */
    private fun showStudentDetails() {
        // Retrieve student information from string resources
        val name = getString(R.string.student_name)
        val rollNumber = getString(R.string.student_roll_number)
        val course = getString(R.string.student_course)
        val email = getString(R.string.student_email)

        // Create a formatted message with all student details
        val details = """
            Student Details:
            Name: $name
            Roll No: $rollNumber
            Course: $course
            Email: $email
        """.trimIndent()

        // Display the details in a Toast message
        // LENGTH_LONG ensures the message stays visible longer
        Toast.makeText(this, details, Toast.LENGTH_LONG).show()
    }

    /**
     * onStart - Called when the activity becomes visible to the user
     * Part of the Activity Lifecycle
     */
    override fun onStart() {
        super.onStart()
        // Activity is becoming visible
    }

    /**
     * onResume - Called when the activity starts interacting with the user
     * Part of the Activity Lifecycle
     */
    override fun onResume() {
        super.onResume()
        // Activity is now in the foreground and user can interact with it
    }

    /**
     * onPause - Called when the activity is partially obscured
     * Part of the Activity Lifecycle
     */
    override fun onPause() {
        super.onPause()
        // Activity is partially obscured, another activity is in the foreground
    }

    /**
     * onStop - Called when the activity is no longer visible
     * Part of the Activity Lifecycle
     */
    override fun onStop() {
        super.onStop()
        // Activity is no longer visible
    }

    /**
     * onDestroy - Called before the activity is destroyed
     * Part of the Activity Lifecycle
     */
    override fun onDestroy() {
        super.onDestroy()
        // Activity is being destroyed, perform cleanup here
    }
}
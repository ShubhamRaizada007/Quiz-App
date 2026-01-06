package com.example.quizapp

import android.R
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val questions = arrayOf(
        "WAP stand for ?",
        "In android, mini activites are also known as ?",
        "In which of the following is the Android application Framework provided ?",
        "JSON stands for ?",
        "OHA stands for ?",
        "On What is Android web browser-based ?",
        "On which kernel is Android-based on :",
        "The full form of ADB is :",
        "The full form of ANR is : ",
        "The full form of GCM is :",
        "The services in android can be stopped using which of the following method ?",
        "Transient data in Android is.",
        "Under which, an open-source license is Android licensed ?",
        "Identify the topmost layer of Android architecture :",
        "What is a WebKit ?",
        "What is an activity in android?",
        "What is manifest XML in android?",
        "What is the use of a content provider in Android ?",
        "When was Open Handset Alliance announced?",
        "Which language is used by WAP?",
        "While developing android application developers can test their apps on",
        "Who develops DVM ?",
        "Who manages data sharing between applications ?",
        "Why is the view pager used ?",
        "Choose the correct option to find the JSON element length in Android JSON",
        "AAPT stands for",
        "Activity in Android can be killed using?",
        "All layout classes are subclasses of which of the following?",
        "All layout classes are the subclasses of",
        "Among the below virtual machines choose the one which is used by the Android operating system",
        "AVD stands for",
        "Choose among the following tabs in which an error is shown",
        "Choose the built-in database of Android .",
        " The full form of APK is",
        "Choose the correct technique to refresh the dynamic content in Android.",
        "Choose the option which is contained in the src folder",
        "Full form of NDK is _______",
        "Identify among the following which is not a state in the service lifecycle.",
        "Identify among the one which is used to log debug messages.",
        "Identify the language on which Android is based upon.",
        "Identify the parent class of activity."
    )
    private val options = arrayOf(
        arrayOf(
            "Wireless Application Protocol",
            "Wireless Application Program",
            "Wireless Application Portal",
            "Wireless Application Parts"
        ),
        arrayOf("Adapter", "Activity", "Fragments", "None"),
        arrayOf("Zip file", "Jar file", "Object File", "EXE File"),
        arrayOf(
            "JavaScript Oriented Notation",
            "JavaScript Object Native",
            "JavaScript Object Notation",
            "None"
        ),
        arrayOf(
            "Open Handset Alliance",
            "Open Handset Association",
            "Open Handset Application",
            "Open Host Application"
        ),
        arrayOf("Safari", "Firefox", "Open-source WebKit", "Chrome"),
        arrayOf("Window", "Mac", "Linux", "Redhat"),
        arrayOf(
            "Android Delete Bridge",
            "Android Debug Bridge",
            "Android Destroy Bridge",
            "Android Developed Bridge"
        ),
        arrayOf(
            "Application not rendering",
            "Application not responding",
            " Application not reacting",
            "Application not reachable"
        ),
        arrayOf(
            "Google Centre Messaging",
            "Google Cloud Messaging",
            "Google Account",
            "None account manager"
        ),
        arrayOf(
            "system.exit() method",
            "stopSelf() and stopService() method",
            "finish() method",
            "end() method"
        ),
        arrayOf("Secure data", "Permanent Data", "Temporary Data", "Logical Data"),
        arrayOf("OSS", "Apache/MIT", "Gnus GPL", "Sourceforce"),
        arrayOf(
            "Applications",
            "Application Framework",
            "Linux Kernel",
            "System libraries and android runtime"
        ),
        arrayOf("Database Server", "Browser Engine", "Database Engine", "None"),
        arrayOf(
            "android class",
            "android package",
            "A single screen in an application with supporting java code",
            "None Of the above"
        ),
        arrayOf(
            "It has information about layout in an application",
            "It has all the information about an application",
            "It has the information about acitvities in an application",
            "None"
        ),
        arrayOf(
            "For Sharing the data between applications",
            "For storing the data in the database",
            "For sending the data from an application to another application",
            "None of the above"
        ),
        arrayOf("2004", "2005", "2006", "2007"),
        arrayOf("SGML", "WML", "XML", "HTML"),
        arrayOf(
            "Emulators in Android SDK",
            "Android Phone",
            "Third PartY Emulator",
            "All the above"
        ),
        arrayOf("Dan Bornstein", "Dennis Ritchie", "Linus Torvald", "None"),
        arrayOf("Telephony managers", "Location manager", "Content providers", "Activity manager"),
        arrayOf("Paging down list items", "Swiping Fragments", "Swiping Activities", "None"),
        arrayOf("sum()", "add()", "count()", "length()"),
        arrayOf(
            "Android activity packaging tool",
            "Android action packaging tool",
            "Android asset packaging tool",
            "None"
        ),
        arrayOf("finishActivity (int requestCode)", "finish() method", "neither a and b", "None"),
        arrayOf("android.widget", "android.view.view", "android.view.Viewgroup", "None"),
        arrayOf("android.widget", "android.view.View", "android.view.ViewGroup", "None"),
        arrayOf("Dalvik operating system", "JVM", "Simple virtual machine", "None"),
        arrayOf(
            "Active Virtual Display",
            "Android Virtual Display",
            "Android Virtual Device",
            "Active Virtual Device"
        ),
        arrayOf("ADB logs", "Memory", "CPU", "Logcat"),
        arrayOf("MySQL", "SQLite", "Oracle", "None"),
        arrayOf(
            "Android Page Kit",
            "Android Phone Kit",
            "Android Package Kit",
            "Android Photo Kit"
        ),
        arrayOf("Java", "Android", "Ajax", "None"),
        arrayOf("Manifest", "Java Source Code", "XML", "All of them"),
        arrayOf(
            "Native Development Key",
            "Native Development Kit",
            "New Development Kit",
            "Net Development Kit"
        ),
        arrayOf("Running", "Start", "Paused", "Destroyed"),
        arrayOf("Log.R()", "Log.d()", "Log.D()", "Log.r()"),
        arrayOf("Python", "C++", "Java", "None"),
        arrayOf("contextThemeWrapper", "context", "object", "None"),
    )

    private val correctAnswers = arrayOf(
        0,
        2,
        1,
        2,
        0,
        2,
        2,
        1,
        1,
        1,
        1,
        2,
        1,
        0,
        1,
        2,
        1,
        0,
        2,
        1,
        3,
        0,
        2,
        1,
        3,
        2,
        1,
        2,
        2,
        0,
        2,
        3,
        1,
        2,
        2,
        1,
        1,
        2,
        1,
        2,
        0
    )
    private var correctQuestionIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayQuestion()

        binding.option1Button.setOnClickListener {
            checkAnswer(0)
        }
        binding.option2Button.setOnClickListener {
            checkAnswer(1)
        }
        binding.option3Button.setOnClickListener {
            checkAnswer(2)
        }
        binding.option4Button.setOnClickListener {
            checkAnswer(3)
        }
        binding.restartButton.setOnClickListener {
            restartQuiz()
        }
    }

    private fun correctButtonColors(buttonIndex: Int) {
        when (buttonIndex) {
            0 -> binding.option1Button.setBackgroundColor(Color.GREEN)
            1 -> binding.option2Button.setBackgroundColor(Color.GREEN)
            2 -> binding.option3Button.setBackgroundColor(Color.GREEN)
            3 -> binding.option4Button.setBackgroundColor(Color.GREEN)
        }
    }

    private fun wrongButtonColors(buttonIndex: Int) {
        when (buttonIndex) {
            0 -> binding.option1Button.setBackgroundColor(Color.RED)
            1 -> binding.option2Button.setBackgroundColor(Color.RED)
            2 -> binding.option3Button.setBackgroundColor(Color.RED)
            3 -> binding.option4Button.setBackgroundColor(Color.RED)
        }
    }

    private fun resetButtonColors() {
        binding.option1Button.setBackgroundColor(Color.rgb(50, 59, 96))
        binding.option2Button.setBackgroundColor(Color.rgb(50, 59, 96))
        binding.option3Button.setBackgroundColor(Color.rgb(50, 59, 96))
        binding.option4Button.setBackgroundColor(Color.rgb(50, 59, 96))
    }

    private fun showResults() {
        Toast.makeText(this, "Your score: $score out of ${questions.size}", Toast.LENGTH_LONG)
            .show()
        binding.restartButton.isEnabled = true
    }

    private fun displayQuestion() {
        binding.questionText.text = questions[correctQuestionIndex]
        binding.option1Button.text = options[correctQuestionIndex][0]
        binding.option2Button.text = options[correctQuestionIndex][1]
        binding.option3Button.text = options[correctQuestionIndex][2]
        binding.option4Button.text = options[correctQuestionIndex][3]
        resetButtonColors()
    }

    private fun checkAnswer(selectedAnswerIndex: Int) {
        val correctAnswerIndex = correctAnswers[correctQuestionIndex]

        if (selectedAnswerIndex == correctAnswerIndex) {
            score++
            correctButtonColors(selectedAnswerIndex)

        } else {
            wrongButtonColors(selectedAnswerIndex)
            correctButtonColors(correctAnswerIndex)
        }
        if (correctQuestionIndex < questions.size - 1) {
            correctQuestionIndex++
            binding.questionText.postDelayed({ displayQuestion() }, 1000)
        } else {
            showResults()
        }

    }

    private fun restartQuiz() {
        correctQuestionIndex = 0
        score = 0
        displayQuestion()
        binding.restartButton.isEnabled = false
    }
}
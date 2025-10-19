package com.example.lab1ex2peregudov

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    
    private lateinit var tvScrambledWord: TextView
    private lateinit var etUserInput: EditText
    private lateinit var btnUnscramble: Button
    private lateinit var tvFeedback: TextView
    
    private val wordsList = listOf(
        "android",
        "kotlin",
        "java",
        "python",
        "programming",
        "computer",
        "developer",
        "software",
        "application",
        "mobile",
        "harvest",
        "year",
        "mountain",
        "ocean",
        "forest",
        "technology",
        "internet",
        "keyboard",
        "screen",
        "database"
    )
    private var currentWord = ""
    private var scrambledWord = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // initialize views
        tvScrambledWord = findViewById(R.id.tvScrambledWord)
        etUserInput = findViewById(R.id.etUserInput)
        btnUnscramble = findViewById(R.id.btnUnscramble)
        tvFeedback = findViewById(R.id.tvFeedback)

        startNewGame()

        btnUnscramble.setOnClickListener {
            checkAnswer()
        }
    }
    
    private fun startNewGame() {
        // pick a random word from the list
        currentWord = wordsList.random()
        
        // scramble the word
        scrambledWord = scrambleWord(currentWord)
        
        // check scrambled word is different from original
        while (scrambledWord == currentWord && currentWord.length > 1) {
            scrambledWord = scrambleWord(currentWord)
        }
        
        // Display scrambled word
        tvScrambledWord.text = scrambledWord
        
        // clear input field
        etUserInput.text.clear()
        
        // hide feedback result
        tvFeedback.visibility = View.GONE
    }
    
    private fun scrambleWord(word: String): String {
        val chars = word.toList().shuffled()
        return chars.joinToString("")
    }
    
    private fun checkAnswer() {
        val userAnswer = etUserInput.text.toString().trim().lowercase()
        
        if (userAnswer.isEmpty()) {
            return
        }
        
        if (userAnswer == currentWord.lowercase()) {
            // correct answer
            showFeedback("RIGHT!", true)
            
            // Start new game after a short delay
            tvFeedback.postDelayed({
                startNewGame()
            }, 1500)
        } else {
            // Wrong answer
            showFeedback("WRONG!", false)
        }
    }
    
    private fun showFeedback(message: String, isCorrect: Boolean) {
        tvFeedback.text = message
        tvFeedback.visibility = View.VISIBLE
        
        if (isCorrect) {
            tvFeedback.setBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
        } else {
            tvFeedback.setBackgroundColor(ContextCompat.getColor(this, android.R.color.darker_gray))
        }
    }
}

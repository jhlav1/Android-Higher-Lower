package com.example.cardgame_1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cardgame_1.Deck
import com.example.cardgame_1.Card
class MainActivity : AppCompatActivity() {

    private lateinit var deck: Deck
    private var currentCard: Card? = null
    private var score = 0  // Hur många rätt gissningar

    // När skärmen startar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        deck = Deck()  // Ny blandad lek
        startNewGame()  // visar första kort

        findViewById<Button>(R.id.btn_higher).setOnClickListener { makeGuess(true) }
        findViewById<Button>(R.id.btn_lower).setOnClickListener { makeGuess(false) }

        findViewById<Button>(R.id.btn_back_to_menu).setOnClickListener {
            finish()  // Går tillbaka till MainMenuActivity
        }

    }
    private fun startNewGame() {
        score = 0
        findViewById<TextView>(R.id.tv_score).text = "Poäng: 0"
        findViewById<TextView>(R.id.tv_status).text = "Vad blir nästa kort?"
        deck.reset()     // Ny blandad lek
        showNextCard()   // visa första kort
    }
    // Kolla om gissningen var rätt
    private fun makeGuess(guessHigher: Boolean) {
        val nextCard = deck.drawCard() ?: return

        val isCorrect = if (guessHigher) {
            nextCard.rank > currentCard!!.rank
        } else {
            nextCard.rank < currentCard!!.rank
        }
        // +1 poäng vid rätt
        if (isCorrect) {
            score++
            findViewById<TextView>(R.id.tv_status).text = "Rätt! Bra jobbat!"
            findViewById<TextView>(R.id.tv_score).text = "Poäng: $score"
        } else {
            findViewById<TextView>(R.id.tv_status).text = "Fel... nästa chans!"
        }

        currentCard = nextCard  // Det nya kortet blir nuvarande
        showNextCard()    // Visa det nya kortet
    }

    // Dra nytt kort från leken
    private fun showNextCard() {
        currentCard = deck.drawCard()
        if (currentCard != null) {

            val suitSymbol = when (currentCard!!.suit) {
                0 -> "♥"
                1 -> "♦"
                2 -> "♣"
                else -> "♠"
            }
            val rankText = when (currentCard!!.rank) {
                1 -> "A"
                11 -> "J"
                12 -> "Q"
                13 -> "K"
                else -> currentCard!!.rank.toString()
            }


        } else {
            findViewById<TextView>(R.id.tv_status).text = "Kortleken tog slut!\nSlutpoäng: $score"
        }
    }










}
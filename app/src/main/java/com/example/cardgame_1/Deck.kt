package com.example.cardgame_1

class Deck {
    //suit = kortets färg ; rank = kortets värde
        private val cards = mutableListOf<Card>()

        init {
            // Skapa alla 52 kort
            for (suit in 0..3) {
                for (rank in 1..13) {
                    cards.add(Card(suit, rank))
                }
            }
            cards.shuffle()
        }

        private var currentIndex = 0

        fun drawCard(): Card? {
            return if (currentIndex < cards.size) {
                cards[currentIndex++]
            } else {
                null
            }
        }

        fun reset() {
            cards.shuffle()
            currentIndex = 0
        }

}
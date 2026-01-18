package com.example.cardgame_1

// suit = kortets färg ; rank = kortets värde
data class Card(val suit: Int, val rank: Int) {
        // suit: 0=♥, 1=♦, 2=♣, 3=♠
        // rank: 1 = ess, 2–10, 11=knäckt, 12=dam, 13=kung
    }

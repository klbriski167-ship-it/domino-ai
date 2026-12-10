
package com.dominoai.app

data class DominoTile(
    val a: Int,
    val b: Int
) {
    val points: Int get() = a + b
    val isDouble: Boolean get() = a == b
    fun matches(number: Int) = a == number || b == number
    fun other(number: Int) =
        if (a == number) b else if (b == number) a else -1
}

class DominoEngine {

    val hands = MutableList(4) {
        mutableListOf<DominoTile>()
    }

    val board = mutableListOf<DominoTile>()

    var currentPlayer = 0
        private set

    var leftEnd = -1
        private set

    var rightEnd = -1
        private set

    var passCount = 0
        private set

    var finished = false
        private set

    var winner = -1
        private set

    fun start() {
        val deck = mutableListOf<DominoTile>()

        for (a in 0..6) {
            for (b in a..6) {
                deck.add(DominoTile(a, b))
            }
        }

        deck.shuffle()

        for (i in 0..3) {
            hands[i].clear()
            repeat(7) {
                hands[i].add(deck.removeAt(0))
            }
        }

        board.clear()
        leftEnd = -1
        rightEnd = -1
        passCount = 0
        finished = false
        winner = -1

        currentPlayer = hands.indexOfFirst {
            it.contains(DominoTile(6, 6))
        }
    }

    fun playableMoves(player: Int): List<DominoTile> {
        if (finished || player !in 0..3) return emptyList()

        return hands[player].filter { tile ->
            if (board.isEmpty()) {
                tile == DominoTile(6, 6)
            } else {
                tile.matches(leftEnd) ||
                tile.matches(rightEnd)
            }
        }
    }

    fun play(player: Int, tile: DominoTile): Boolean {
        if (finished || player != currentPlayer) return false
        if (!hands[player].contains(tile)) return false
        if (tile !in playableMoves(player)) return false

        if (board.isEmpty()) {
            leftEnd = 6
            rightEnd = 6
        } else if (tile.matches(leftEnd)) {
            leftEnd = tile.other(leftEnd)
        } else {
            rightEnd = tile.other(rightEnd)
        }

        board.add(tile)
        hands[player].remove(tile)
        passCount = 0

        if (hands[player].isEmpty()) {
            finished = true
            winner = player
        } else {
            nextPlayer()
        }

        return true
    }

    fun pass(player: Int): Boolean {
        if (finished || player != currentPlayer) return false
        if (playableMoves(player).isNotEmpty()) return false

        passCount++

        if (passCount >= 4) {
            finished = true
            winner = hands.indices.minByOrNull {
                hands[it].sumOf { tile -> tile.points }
            } ?: -1
        } else {
            nextPlayer()
        }

        return true
    }

    private fun nextPlayer() {
        currentPlayer = (currentPlayer + 1) % 4
    }
}

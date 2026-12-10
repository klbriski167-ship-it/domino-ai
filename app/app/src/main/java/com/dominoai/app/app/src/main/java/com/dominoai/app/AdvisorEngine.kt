
package com.dominoai.app

class AdvisorEngine {

    fun recommend(
        myHand: List<DominoTile>,
        playedCards: List<DominoTile>,
        leftEnd: Int,
        rightEnd: Int,
        blockedNumbers: Set<Int> = emptySet()
    ): DominoTile? {

        val possible = myHand.filter {
            it.matches(leftEnd) || it.matches(rightEnd)
        }

        if (possible.isEmpty()) return null

        val fullDeck = (0..6).flatMap { a ->
            (a..6).map { b -> DominoTile(a, b) }
        }

        val unseen = fullDeck.filterNot {
            it in myHand || it in playedCards
        }

        return possible.maxByOrNull { tile ->

            val remainingHand = myHand.filterNot {
                it == tile
            }

            val flexibility = remainingHand.sumOf { card ->
                unseen.count {
                    it.matches(card.a) || it.matches(card.b)
                }
            }

            val blockedBonus =
                (if (tile.a in blockedNumbers) 3 else 0) +
                (if (tile.b in blockedNumbers) 3 else 0)

            val doubleBonus = if (tile.isDouble) 2 else 0

            flexibility + blockedBonus + doubleBonus +
                tile.points
        }
    }
}


package com.dominoai.app

class NightmareAI {

    fun chooseMove(
        hand: List<DominoTile>,
        left: Int,
        right: Int,
        played: List<DominoTile>
    ): DominoTile? {

        val possible = hand.filter {
            it.matches(left) || it.matches(right)
        }

        if (possible.isEmpty()) return null

        val remaining = (0..6).flatMap { a ->
            (a..6).map { b -> DominoTile(a, b) }
        }.filterNot { it in hand || it in played }

        return possible.maxWithOrNull(
            compareBy<DominoTile> { tile ->
                val future = hand.filterNot { it == tile }
                val nextCount = future.count {
                    it.matches(tile.a) || it.matches(tile.b)
                }

                -nextCount
            }.thenBy { tile ->
                tile.points
            }.thenBy { tile ->
                remaining.count {
                    it.matches(tile.a) || it.matches(tile.b)
                }
            }
        )
    }
}

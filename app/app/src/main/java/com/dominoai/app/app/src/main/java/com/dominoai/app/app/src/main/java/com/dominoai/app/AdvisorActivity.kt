
package com.dominoai.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class AdvisorActivity : Activity() {

    private val engine = AdvisorEngine()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(12, 24, 21))
        }

        fun addLabel(text: String) {
            root.addView(TextView(this).apply {
                this.text = text
                textSize = 16f
                setTextColor(Color.WHITE)
                setPadding(0, 16, 0, 8)
            })
        }

        fun addInput(hint: String): EditText {
            return EditText(this).also {
                it.hint = hint
                it.setHintTextColor(Color.GRAY)
                it.setTextColor(Color.WHITE)
                root.addView(it)
            }
        }

        addLabel("♛ DOMINO AI ADVISOR")
        addLabel("Masukkan 7 kartu tanganmu")
        val handInput = addInput("Contoh: 6-6, 6-4, 5-3, 4-2, 3-2, 2-1, 1-0")

        addLabel("Kartu yang sudah keluar")
        val playedInput = addInput("Contoh: 6-3, 5-5, 4-4")

        addLabel("Angka ujung kiri dan kanan meja")
        val leftInput = addInput("Angka kiri (0-6)")
        val rightInput = addInput("Angka kanan (0-6)")

        val result = TextView(this).apply {
            text = "Rekomendasi akan muncul di sini."
            textSize = 18f
            setTextColor(Color.rgb(230, 184, 75))
            gravity = Gravity.CENTER
            setPadding(8, 24, 8, 24)
        }

        val analyze = Button(this).apply {
            text = "ANALISIS KARTU"
            setOnClickListener {
                try {
                    fun parseCards(value: String): List<DominoTile> {
                        if (value.isBlank()) return emptyList()
                        return value.split(",").map {
                            val parts = it.trim().split("-")
                            require(parts.size == 2)
                            val a = parts[0].trim().toInt()
                            val b = parts[1].trim().toInt()
                            require(a in 0..6 && b in 0..6)
                            DominoTile(minOf(a, b), maxOf(a, b))
                        }
                    }

                    val hand = parseCards(handInput.text.toString())
                    val played = parseCards(playedInput.text.toString())

                    require(hand.size == 7) {
                        "Masukkan tepat 7 kartu!"
                    }

                    require((hand + played).distinct().size ==
                        hand.size + played.size) {
                        "Ada kartu yang dimasukkan dua kali!"
                    }

                    val left = leftInput.text.toString().toInt()
                    val right = rightInput.text.toString().toInt()

                    require(left in 0..6 && right in 0..6)

                    val choice = engine.recommend(
                        hand, played, left, right
                    )

                    result.text = if (choice != null) {
                        "SARAN AI:\n${choice.a} | ${choice.b}\n\n" +
                        "Jumlah titik: ${choice.points}"
                    } else {
                        "Tidak ada kartu yang bisa dimainkan."
                    }

                } catch (e: Exception) {
                    result.text = "Input belum benar. Periksa kembali kartu dan angka."
                }
            }
        }

        root.addView(analyze)
        root.addView(result)
        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }
}

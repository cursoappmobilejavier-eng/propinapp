package com.example.propinapp.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.propinapp.databinding.ActivityResultBinding
import java.text.NumberFormat
import kotlin.math.ceil

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding
    private var totalTipsToSplit: Double = 0.0
    private var splitBy: Int = 1

    companion object {
        const val EXTRA_TOTAL_BILL = "EXTRA_TOTAL_BILL"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        totalTipsToSplit = intent.getDoubleExtra(EXTRA_TOTAL_BILL, 0.0)

        setupViews()
        setupListeners()
        updateCalculation()
    }

    private fun setupViews() {
        binding.tvTotalBill.text = "Bote de propinas: ${formatCurrency(totalTipsToSplit)}"
        binding.tvSplitValue.text = splitBy.toString()
    }

    private fun setupListeners() {
        binding.btnIncrement.setOnClickListener {
            splitBy++
            updateCalculation()
        }

        binding.btnDecrement.setOnClickListener {
            if (splitBy > 1) {
                splitBy--
                updateCalculation()
            }
        }
    }

    private fun updateCalculation() {
        binding.tvSplitValue.text = splitBy.toString()

        val tipPerPerson = totalTipsToSplit / splitBy
        val roundedTipPerPerson = ceil(tipPerPerson * 100) / 100

        binding.tvTotalPerPerson.text = formatCurrency(roundedTipPerPerson)
    }

    private fun formatCurrency(amount: Double): String {
        return NumberFormat.getCurrencyInstance().format(amount)
    }
}

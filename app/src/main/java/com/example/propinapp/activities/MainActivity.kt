package com.example.propinapp.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.propinapp.Bill
import com.example.propinapp.adapter.BillAdapter
import com.example.propinapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val billList = mutableListOf<Bill>()
    private lateinit var billAdapter: BillAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()
    }

    private fun setupRecyclerView() {
        billAdapter = BillAdapter(billList)
        binding.rvBills.adapter = billAdapter
    }

    private fun setupListeners() {
        binding.btnAddBill.setOnClickListener {
            addBillToList()
        }

        binding.btnCalculate.setOnClickListener {
            val totalAmount = billList.sumOf { it.amount }

            if (totalAmount == 0.0) {
                Toast.makeText(this, "Añade al menos una propina para calcular", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra(ResultActivity.EXTRA_TOTAL_BILL, totalAmount)

            startActivity(intent)
        }
    }

    private fun addBillToList() {
        val placeName = binding.etPlaceName.text.toString()
        val amountString = binding.etAmount.text.toString()

        if (placeName.isBlank() || amountString.isBlank()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountString.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            Toast.makeText(this, "Introduce un monto válido", Toast.LENGTH_SHORT).show()
            return
        }

        val newBill = Bill(placeName, amount)
        billList.add(newBill)

        billAdapter.notifyItemInserted(billList.size - 1)

        binding.etPlaceName.text?.clear()
        binding.etAmount.text?.clear()
    }
}

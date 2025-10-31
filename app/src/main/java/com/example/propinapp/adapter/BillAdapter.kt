package com.example.propinapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.propinapp.Bill
import com.example.propinapp.databinding.ItemBillBinding
import java.text.NumberFormat

class BillAdapter(private val bills: List<Bill>) : RecyclerView.Adapter<BillAdapter.BillViewHolder>() {

    inner class BillViewHolder(val binding: ItemBillBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BillViewHolder {
        val binding = ItemBillBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BillViewHolder(binding)
    }

    override fun getItemCount(): Int = bills.size

    override fun onBindViewHolder(holder: BillViewHolder, position: Int) {
        val bill = bills[position]
        holder.binding.tvPlaceName.text = bill.placeName

        val formattedAmount = NumberFormat.getCurrencyInstance().format(bill.amount)
        holder.binding.tvAmount.text = formattedAmount
    }
}

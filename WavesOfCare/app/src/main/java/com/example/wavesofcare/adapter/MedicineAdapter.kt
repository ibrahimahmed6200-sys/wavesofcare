package com.example.wavesofcare.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.wavesofcare.DetailsActivity
import com.example.wavesofcare.Medicine
import com.example.wavesofcare.R
import android.content.Intent

class MedicineAdapter(
    val context: Context,
    val list: MutableList<Medicine>
) : RecyclerView.Adapter<MedicineAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val medicineImage: ImageView =
            itemView.findViewById(R.id.medicineImage)

        val medicineName: TextView =
            itemView.findViewById(R.id.medicineName)

        val medicinePrice: TextView =
            itemView.findViewById(R.id.medicinePrice)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(context)
            .inflate(R.layout.medicine_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]

        holder.medicineName.text = item.name
        holder.medicinePrice.text = item.price

        Glide.with(context)
            .load(item.image)
            .into(holder.medicineImage)
        holder.itemView.setOnClickListener {

            val intent = Intent(
                context,
                DetailsActivity::class.java
            )

            intent.putExtra("name", item.name)
            intent.putExtra("price", item.price)
            intent.putExtra("description", item.description)
            intent.putExtra("image", item.image)

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }
}
package com.example.wavesofcare.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast

import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley

import com.example.wavesofcare.Medicine
import com.example.wavesofcare.MedicineAdapter
import com.example.wavesofcare.R

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView

    private lateinit var medicineList: ArrayList<Medicine>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view =
            inflater.inflate(
                R.layout.fragment_home,
                container,
                false
            )

        recyclerView =
            view.findViewById(R.id.recyclerViewMedicines)

        recyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        medicineList = ArrayList()

        getMedicines()

        return view
    }

    private fun getMedicines() {

        val url =
            "http://10.0.2.2/wavesofcare/getmedicines.php"

        val request = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,

            { response ->

                medicineList.clear()

                for (i in 0 until response.length()) {

                    val obj =
                        response.getJSONObject(i)

                    val medicine = Medicine(

                        obj.getString("medicine_id"),

                        obj.getString("name"),

                        obj.getString("description"),

                        obj.getString("price"),

                        obj.getString("stock"),

                        obj.getString("image_url"),

                        obj.getString("category")
                    )

                    medicineList.add(medicine)
                }

                recyclerView.adapter =
                    MedicineAdapter(
                        requireContext(),
                        medicineList
                    )
            },

            {

                Toast.makeText(
                    requireContext(),
                    "Failed to load medicines",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        Volley.newRequestQueue(requireContext())
            .add(request)
    }
}
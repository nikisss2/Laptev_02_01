package com.example.mdk0103_v1_laptev

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.util.Locale

class SelectFigureFragment : Fragment() {

    //разметка выбора фигуры
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_select_figure, container, false)

    //настройка списка и расчета
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val ivFigure = view.findViewById<ImageView>(R.id.ivFigure)
        val spFigure = view.findViewById<Spinner>(R.id.spFigure)
        val etData = view.findViewById<EditText>(R.id.etData)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        val adapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.figures,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spFigure.adapter = adapter

        spFigure.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            //смена картинки и формулы
            override fun onItemSelected(parent: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                ivFigure.setImageResource(
                    if (pos == 0) R.drawable.img_triangle else R.drawable.img_circle
                )
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnCalculate.setOnClickListener {
            val figure = spFigure.selectedItem.toString()
            val nums = etData.text.toString()
                .trim()
                .replace(',', '.')
                .split(Regex("[\\s;]+"))
                .mapNotNull { it.toDoubleOrNull() }

            val resultText = if (spFigure.selectedItemPosition == 0) {
                if (nums.size < 2) {
                    Toast.makeText(requireContext(), "Введите a и b через пробел", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                val p = 2 * nums[0] + nums[1]
                "P = ${String.format(Locale.US, "%.2f", p)}"
            } else {
                if (nums.isEmpty()) {
                    Toast.makeText(requireContext(), "Введите P", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                val r = nums[0] / (2 * Math.PI)
                "R = ${String.format(Locale.US, "%.2f", r)}"
            }

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, ResultFragment.newInstance(figure, resultText))
                .addToBackStack(null)
                .commit()
        }
    }
}

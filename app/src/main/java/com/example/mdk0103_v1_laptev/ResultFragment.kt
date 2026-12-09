package com.example.mdk0103_v1_laptev

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

class ResultFragment : Fragment() {

    companion object {
        //передача результата в аргументы
        fun newInstance(figure: String, result: String): ResultFragment {
            return ResultFragment().apply {
                arguments = Bundle().apply {
                    putString("figure", figure)
                    putString("result", result)
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_result, container, false)

    //вывод фигуры и ответа
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val tvFigureName = view.findViewById<TextView>(R.id.tvFigureName)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnBack = view.findViewById<Button>(R.id.btnBack)

        val figure = arguments?.getString("figure").orEmpty()
        val result = arguments?.getString("result").orEmpty()

        if (figure.isNotEmpty()) tvFigureName.text = figure
        if (result.isNotEmpty()) tvResult.text = result

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }
    }
}

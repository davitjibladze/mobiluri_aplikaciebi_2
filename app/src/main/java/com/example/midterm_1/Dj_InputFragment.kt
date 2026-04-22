package com.example.midterm_1

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class Dj_InputFragment : Fragment(R.layout.fragment_dj_input) {

    interface OnCalculateClickListener {
        fun onCalculate(model: FinanceModel)
    }

    private var listener: OnCalculateClickListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        listener = context as? OnCalculateClickListener
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val salaryEdit = view.findViewById<EditText>(R.id.dj_edit_salary)
        val rentEdit = view.findViewById<EditText>(R.id.dj_edit_rent)
        val foodEdit = view.findViewById<EditText>(R.id.dj_edit_food)
        val calculateBtn = view.findViewById<Button>(R.id.dj_btn_calculate)

        calculateBtn.setOnClickListener {
            val model = FinanceModel(
                salary = salaryEdit.text.toString().toDoubleOrNull() ?: 0.0,
                rent = rentEdit.text.toString().toDoubleOrNull() ?: 0.0,
                food = foodEdit.text.toString().toDoubleOrNull() ?: 0.0
            )
            listener?.onCalculate(model)
        }
    }
}
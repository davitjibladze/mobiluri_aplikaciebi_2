package com.example.midterm_1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment

class Dj_ResultFragment : Fragment(R.layout.fragment_dj_result) {

    private val financeManager = FinanceManager()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val incomeText = view.findViewById<TextView>(R.id.dj_text_income)
        val expensesText = view.findViewById<TextView>(R.id.dj_text_expenses)
        val savingsText = view.findViewById<TextView>(R.id.dj_text_savings)
        val identityText = view.findViewById<TextView>(R.id.dj_text_identity)
        val backBtn = view.findViewById<Button>(R.id.dj_btn_back)

        val model = FinanceModel(
            salary = arguments?.getDouble(ARG_SALARY) ?: 0.0,
            rent = arguments?.getDouble(ARG_RENT) ?: 0.0,
            food = arguments?.getDouble(ARG_FOOD) ?: 0.0
        )

        val income = financeManager.calculateIncome(model)
        val expenses = financeManager.calculateExpenses(model)
        val savings = financeManager.calculateSavings(model)
        val savingsPercent = financeManager.calculateSavingsPercent()
        val personalSavings = financeManager.calculatePersonalSavings(model)

        incomeText.text = "Income: $income"
        expensesText.text = "Expenses: $expenses"
        savingsText.text =
            "Savings: $savings\nPersonal percent: $savingsPercent%\nCalculated personal savings: $personalSavings"

        identityText.text = "Davit Jibladze\n2006"

        val color = if (income < expenses) {
            ContextCompat.getColor(requireContext(), R.color.bad_red)
        } else {
            ContextCompat.getColor(requireContext(), R.color.good_green)
        }

        savingsText.setTextColor(color)

        backBtn.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        private const val ARG_SALARY = "arg_salary"
        private const val ARG_RENT = "arg_rent"
        private const val ARG_FOOD = "arg_food"

        fun newInstance(model: FinanceModel): Dj_ResultFragment {
            return Dj_ResultFragment().apply {
                arguments = Bundle().apply {
                    putDouble(ARG_SALARY, model.salary)
                    putDouble(ARG_RENT, model.rent)
                    putDouble(ARG_FOOD, model.food)
                }
            }
        }
    }
}
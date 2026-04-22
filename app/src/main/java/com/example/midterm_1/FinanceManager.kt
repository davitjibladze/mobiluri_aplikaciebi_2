package com.example.midterm_1

class FinanceManager {

    fun calculateIncome(model: FinanceModel): Double {
        return model.salary
    }

    fun calculateExpenses(model: FinanceModel): Double {
        return model.rent + model.food
    }

    fun calculateSavings(model: FinanceModel): Double {
        return calculateIncome(model) - calculateExpenses(model)
    }

    fun calculateSavingsPercent(): Int {
        return 7 + 6
    }

    fun calculatePersonalSavings(model: FinanceModel): Double {
        val savings = calculateSavings(model)
        val percent = calculateSavingsPercent()
        return savings * percent / 100.0
    }
}
package com.example.midterm_1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), Dj_InputFragment.OnCalculateClickListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.dj_fragment_container, Dj_InputFragment())
                .commit()
        }
    }

    override fun onCalculate(model: FinanceModel) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.dj_fragment_container, Dj_ResultFragment.newInstance(model))
            .addToBackStack(null)
            .commit()
    }
}
package com.example.animetest.calculator.presentation.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.example.animetest.R
import com.example.animetest.calculator.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class CalculatorActivity : AppCompatActivity() {

    private val viewModel: CalculatorViewModel by viewModel()

    private lateinit var expressionEditText: EditText
    private lateinit var calculateButton: Button
    private lateinit var resultTextView: TextView
    private lateinit var errorTextView: TextView
    private lateinit var backButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        initViews()
        setupListeners()
        observeViewModel()
    }

    private fun initViews() {
        expressionEditText = findViewById(R.id.expressionEditText)
        calculateButton = findViewById(R.id.calculateButton)
        resultTextView = findViewById(R.id.resultTextView)
        errorTextView = findViewById(R.id.errorTextView)
        backButton = findViewById(R.id.backButton)
    }

    private fun setupListeners() {
        calculateButton.setOnClickListener {
            val expression = expressionEditText.text.toString().trim()
            if (expression.isNotEmpty()) {
                viewModel.calculate(expression)
            } else {
                showError("Введите выражение")
            }
        }

        backButton.setOnClickListener {
            finish()
        }

        expressionEditText.setOnClickListener {
            viewModel.clearError()
            hideError()
        }
    }

    private fun observeViewModel() {
        viewModel.result.observe(this) { result ->
            resultTextView.text = "Результат: $result"
        }

        viewModel.error.observe(this) { error ->
            error?.let { showError(it) }
        }
    }

    private fun showError(message: String) {
        errorTextView.text = message
        errorTextView.visibility = TextView.VISIBLE
    }

    private fun hideError() {
        errorTextView.visibility = TextView.GONE
    }
}
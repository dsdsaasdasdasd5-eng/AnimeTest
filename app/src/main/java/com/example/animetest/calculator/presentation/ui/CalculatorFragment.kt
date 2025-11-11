package com.example.animetest.calculator.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.animetest.R
import com.example.animetest.calculator.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class CalculatorFragment : Fragment() {

    private val viewModel: CalculatorViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.activity_calculator, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val expressionEditText: EditText = view.findViewById(R.id.expressionEditText)
        val calculateButton: Button = view.findViewById(R.id.calculateButton)
        val resultTextView: TextView = view.findViewById(R.id.resultTextView)
        val errorTextView: TextView = view.findViewById(R.id.errorTextView)
        val backButton: Button = view.findViewById(R.id.backButton)

        backButton.visibility = View.GONE

        calculateButton.setOnClickListener {
            val expression = expressionEditText.text.toString().trim()
            if (expression.isNotEmpty()) {
                viewModel.calculate(expression)
            } else {
                errorTextView.text = getString(R.string.enter_expression)
                errorTextView.visibility = TextView.VISIBLE
            }
        }

        expressionEditText.setOnClickListener {
            errorTextView.visibility = View.GONE
        }

        viewModel.result.observe(viewLifecycleOwner) { result ->
            resultTextView.text = getString(R.string.result_template, result)
        }
        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                errorTextView.text = it
                errorTextView.visibility = TextView.VISIBLE
            }
        }
    }
}



package com.example.animetest.auth.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.animetest.R
import com.example.animetest.auth.presentation.AuthViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class RegisterFragment : Fragment() {

    private val viewModel: AuthViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emailEdit: EditText = view.findViewById(R.id.emailEditText)
        val passEdit: EditText = view.findViewById(R.id.passwordEditText)
        val confirmPassEdit: EditText = view.findViewById(R.id.confirmPasswordEditText)
        val registerButton: Button = view.findViewById(R.id.registerButton)
        val toAuthButton: Button = view.findViewById(R.id.toAuthButton)
        val errorText: TextView = view.findViewById(R.id.errorTextView)

        registerButton.setOnClickListener {
            viewModel.register(
                emailEdit.text.toString().trim(),
                passEdit.text.toString(),
                confirmPassEdit.text.toString()
            )
        }
        toAuthButton.setOnClickListener {
            findNavController().navigate(R.id.action_registerFragment_to_authFragment)
        }

        viewModel.authSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                // После регистрации сразу переходим в приложение
                // Переход напрямую к weatherFragment, чтобы не падать из-за отсутствующего action
                findNavController().navigate(R.id.weatherFragment)
            }
        }
        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (error.isNullOrBlank()) {
                errorText.visibility = View.GONE
            } else {
                errorText.text = error
                errorText.visibility = View.VISIBLE
            }
        }
        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            registerButton.isEnabled = !loading
            toAuthButton.isEnabled = !loading
        }
    }
}



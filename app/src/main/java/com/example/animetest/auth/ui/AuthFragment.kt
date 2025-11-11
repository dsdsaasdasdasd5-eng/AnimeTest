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

class AuthFragment : Fragment() {

    private val viewModel: AuthViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_auth, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emailEdit: EditText = view.findViewById(R.id.emailEditText)
        val passEdit: EditText = view.findViewById(R.id.passwordEditText)
        val loginButton: Button = view.findViewById(R.id.loginButton)
        val toRegisterButton: Button = view.findViewById(R.id.toRegisterButton)
        val errorText: TextView = view.findViewById(R.id.errorTextView)

        viewModel.checkAutoLogin()

        loginButton.setOnClickListener {
            viewModel.login(emailEdit.text.toString().trim(), passEdit.text.toString())
        }
        toRegisterButton.setOnClickListener {
            findNavController().navigate(R.id.action_authFragment_to_registerFragment)
        }

        viewModel.authSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                findNavController().navigate(R.id.action_authFragment_to_weatherFragment)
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
            loginButton.isEnabled = !loading
            toRegisterButton.isEnabled = !loading
        }
    }
}



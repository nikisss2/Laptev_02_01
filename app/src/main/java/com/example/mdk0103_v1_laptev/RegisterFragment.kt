package com.example.mdk0103_v1_laptev

import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar

class RegisterFragment : Fragment() {

    //разметка окна регистрации
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_register, container, false)

    //обработка входа и сохранения
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val root = view.findViewById<View>(R.id.rootRegister)
        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)
        val prefs = requireActivity().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

        btnRegister.setOnClickListener {
            val login = etLogin.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            val savedLogin = prefs.getString("login", null)
            val savedPass = prefs.getString("password", null)

            if (login.isEmpty() || pass.isEmpty()) {
                showTopSnackbar(root)
                return@setOnClickListener
            }

            if (savedLogin == null || savedPass == null) {
                prefs.edit().putString("login", login).putString("password", pass).apply()
                openNext()
            } else if (login == savedLogin && pass == savedPass) {
                openNext()
            } else {
                showTopSnackbar(root)
            }
        }
    }

    //переход к выбору фигуры
    private fun openNext() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, SelectFigureFragment())
            .addToBackStack(null)
            .commit()
    }

    //сообщение вверху экрана
    private fun showTopSnackbar(root: View) {
        val sb = Snackbar.make(root, getString(R.string.msg_empty_auth), Snackbar.LENGTH_LONG)
        sb.setAction(getString(R.string.ok)) { sb.dismiss() }
        val params = sb.view.layoutParams as FrameLayout.LayoutParams
        params.gravity = Gravity.TOP
        sb.view.layoutParams = params
        sb.show()
    }
}

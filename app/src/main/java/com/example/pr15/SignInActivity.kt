package com.example.pr15

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SignInActivity : AppCompatActivity() {

    private lateinit var emailEdit: EditText
    private lateinit var passwordEdit: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        emailEdit = findViewById(R.id.email)
        passwordEdit = findViewById(R.id.password)
    }

    fun signin(view: View) {
        val email = emailEdit.text.toString().trim()
        val password = passwordEdit.text.toString().trim()

        if (email.isNotEmpty() && password.isNotEmpty()) {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            AlertDialog.Builder(this)
                .setTitle("Ошибка")
                .setMessage("Заполните все поля!")
                .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                .show()
        }
    }

    fun goToProfile(view: View) {
        val intent = Intent(this, MenuActivity::class.java)
        startActivity(intent)
    }
}
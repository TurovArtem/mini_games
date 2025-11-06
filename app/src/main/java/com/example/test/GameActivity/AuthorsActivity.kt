package com.example.test // Замените на ваш package name

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class AuthorsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_authors)
        // Можно добавить кнопку "Назад" в Toolbar, если нужно
    }
}
package com.example.test // Замените на ваш package name

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate // Для смены темы
import androidx.fragment.app.FragmentManager

import com.example.test.GameActivity
import com.example.test.AuthorsActivity
import com.example.test.SettingsDialogFragment

class MainActivity : AppCompatActivity() {

    // Переменные для настроек (будут загружаться из SharedPreferences)
    private lateinit var sharedPreferences: SharedPreferences
    private var isSoundEnabled: Boolean = true
    private var currentTheme: String = "light" // По умолчанию

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Получаем доступ к SharedPreferences для загрузки настроек
        sharedPreferences = getSharedPreferences(SettingsDialogFragment.PREFS_NAME, Context.MODE_PRIVATE)

        // Загружаем настройки ДО применения темы, чтобы тема применилась корректно
        loadSettings()
        applyTheme() // Применяем тему, загруженную из настроек

        // Устанавливаем макет активности после применения темы
        setContentView(R.layout.activity_main)

        // Инициализируем кнопки
        val buttonPlay: Button = findViewById(R.id.buttonPlay)
        val buttonSettings: Button = findViewById(R.id.buttonSettings)
        val buttonAuthors: Button = findViewById(R.id.buttonAuthors)
        val buttonExit: Button = findViewById(R.id.buttonExit)

        // Настраиваем обработчики нажатий
        buttonPlay.setOnClickListener {
            // Переходим на экран игры
            openGameScreen()
        }

        buttonSettings.setOnClickListener {
            // Открываем диалог настроек
            showSettingsDialog()
        }

        buttonAuthors.setOnClickListener {
            // Открываем экран авторов
            openAuthorsScreen()
        }

        buttonExit.setOnClickListener {
            // Выходим из приложения
            finishAffinity() // Закрывает все активности в стеке приложения
        }
    }

    // Функция для загрузки настроек из SharedPreferences
    private fun loadSettings() {
        isSoundEnabled = sharedPreferences.getBoolean(SettingsDialogFragment.SOUND_ENABLED_KEY, true)
        currentTheme = sharedPreferences.getString(SettingsDialogFragment.THEME_KEY, SettingsDialogFragment.THEME_LIGHT) ?: SettingsDialogFragment.THEME_LIGHT
    }

    // Функция для применения темы к приложению
    private fun applyTheme() {
        when (currentTheme) {
            SettingsDialogFragment.THEME_LIGHT -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO) // Светлая тема
            SettingsDialogFragment.THEME_DARK -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES) // Темная тема
            else -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM) // Системная тема
        }
    }

    // Функция для перехода на экран игры
    private fun openGameScreen() {
        val intent = Intent(this, GameActivity::class.java)
        startActivity(intent)
    }

    // Функция для показа диалога настроек
    private fun showSettingsDialog() {
        val settingsDialog = SettingsDialogFragment()
        // Используем FragmentManager для показа диалога
        settingsDialog.show(supportFragmentManager, "SettingsDialog")
    }

    // Функция для перехода на экран авторов
    private fun openAuthorsScreen() {
        val intent = Intent(this, AuthorsActivity::class.java)
        startActivity(intent)
    }

    // TODO: Реализовать реальную логику включения/выключения звука в игре
    // TODO: Возможно, добавить кнопку "Назад" в AuthorsActivity (в Toolbar)
    // TODO: Добавить возможность выбора системной темы в SettingsDialogFragment
}
package com.example.test // Замените на ваш package name

import android.app.Dialog
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate // Для смены темы
import androidx.fragment.app.DialogFragment

class SettingsDialogFragment : DialogFragment() {

    // lateinit переменные для элементов UI, которые будут проинициализированы в onCreateDialog
    private lateinit var switchSound: Switch
    private lateinit var textThemeLabel: TextView
    private lateinit var buttonLight: Button
    private lateinit var buttonDark: Button
    private lateinit var sharedPreferences: SharedPreferences

    // companion object для констант, чтобы избежать "магических строк"
    companion object {
        // Имя файла SharedPreferences
        const val PREFS_NAME = "game_settings"
        // Ключи для сохранения настроек
        const val SOUND_ENABLED_KEY = "sound_enabled"
        const val THEME_KEY = "theme"
        // Значения для тем
        const val THEME_LIGHT = "light"
        const val THEME_DARK = "dark"
        // const val THEME_SYSTEM = "system" // Можно добавить, если понадобится
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        // Строим AlertDialog
        val builder = android.app.AlertDialog.Builder(requireActivity())
        // Получаем LayoutInflater для инфлейта макета
        val inflater = LayoutInflater.from(requireContext())
        // Инфлейтим макет dialog_settings.xml
        val view = inflater.inflate(R.layout.dialog_settings, null)
        builder.setView(view) // Устанавливаем макет как содержимое диалога

        // Получаем доступ к SharedPreferences
        sharedPreferences = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        // Находим элементы UI в созданном макете
        switchSound = view.findViewById(R.id.switchSound)
        textThemeLabel = view.findViewById(R.id.textTheme) // ID из dialog_settings.xml
        buttonLight = view.findViewById(R.id.buttonThemeLight)
        buttonDark = view.findViewById(R.id.buttonThemeDark)

        // Загружаем сохраненные настройки при создании диалога
        val soundEnabled = sharedPreferences.getBoolean(SOUND_ENABLED_KEY, true)
        val theme = sharedPreferences.getString(THEME_KEY, THEME_LIGHT) ?: THEME_LIGHT // Получаем тему, по умолчанию светлая

        // Инициализируем UI элементами на основе загруженных настроек
        switchSound.isChecked = soundEnabled
        updateSoundText(soundEnabled) // Обновляем текст переключателя в соответствии с его состоянием
        updateThemeButtons(theme) // Устанавливаем состояние кнопок выбора темы

        // --- Устанавливаем обработчики событий ---

        // Обработчик для переключателя звука
        switchSound.setOnCheckedChangeListener { _, isChecked ->
            saveSetting(SOUND_ENABLED_KEY, isChecked) // Сохраняем настройку
            updateSoundText(isChecked) // Обновляем текст переключателя
            // TODO: Здесь можно добавить реальную логику включения/выключения звука в игре
            Toast.makeText(requireContext(), "Звук ${if (isChecked) "включен" else "выключен"}", Toast.LENGTH_SHORT).show()
        }

        // Обработчик для кнопки светлой темы
        buttonLight.setOnClickListener {
            saveSetting(THEME_KEY, THEME_LIGHT) // Сохраняем настройку темы
            applyTheme(THEME_LIGHT)             // Применяем тему
            updateThemeButtons(THEME_LIGHT)     // Обновляем состояние кнопок
            Toast.makeText(requireContext(), "Установлена светлая тема", Toast.LENGTH_SHORT).show()
        }

        // Обработчик для кнопки темной темы
        buttonDark.setOnClickListener {
            saveSetting(THEME_KEY, THEME_DARK)  // Сохраняем настройку темы
            applyTheme(THEME_DARK)              // Применяем тему
            updateThemeButtons(THEME_DARK)      // Обновляем состояние кнопок
            Toast.makeText(requireContext(), "Установлена темная тема", Toast.LENGTH_SHORT).show()
        }

        // TODO: Реализовать выбор системной темы (если потребуется)

        return builder.create() // Возвращаем созданный AlertDialog
    }

    // --- Вспомогательные функции ---

    // Функция для сохранения булевых настроек в SharedPreferences
    private fun saveSetting(key: String, value: Boolean) {
        with(sharedPreferences.edit()) {
            putBoolean(key, value) // Сохраняем булево значение
            apply() // Применяем изменения асинхронно
        }
    }

    // Функция для сохранения строковых настроек в SharedPreferences
    private fun saveSetting(key: String, value: String) {
        with(sharedPreferences.edit()) {
            putString(key, value) // Сохраняем строковое значение
            apply() // Применяем изменения асинхронно
        }
    }

    // Функция для применения темы к приложению
    private fun applyTheme(theme: String) {
        when (theme) {
            THEME_LIGHT -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO) // Светлая тема
            THEME_DARK -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES) // Темная тема
            // TODO: Добавить обработку THEME_SYSTEM
            else -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM) // Если что-то пошло не так или выбрана системная тема
        }
    }

    // Функция для обновления состояния кнопок выбора темы (делает неактивной выбранную)
    private fun updateThemeButtons(selectedTheme: String) {
        buttonLight.isEnabled = selectedTheme != THEME_LIGHT
        buttonDark.isEnabled = selectedTheme != THEME_DARK
        // Если добавите системную тему, нужно будет обновить и ее кнопку
    }

    // Функция для обновления текста переключателя звука
    private fun updateSoundText(isChecked: Boolean) {
        switchSound.text = if (isChecked) {
            getString(R.string.sound_on) // Получаем текст из ресурсов
        } else {
            getString(R.string.sound_off) // Получаем текст из ресурсов
        }
    }
}
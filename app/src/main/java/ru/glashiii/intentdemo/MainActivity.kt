package ru.glashiii.intentdemo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import ru.glashiii.intentdemo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.rootContainer) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.btnExplicit.setOnClickListener {
            val text = readInput() ?: return@setOnClickListener
            val intent = Intent(this, TargetActivity::class.java).apply {
                putExtra(EXTRA_TEXT, text)
            }
            startActivity(intent)
        }

        binding.btnImplicit.setOnClickListener {
            val text = readInput() ?: return@setOnClickListener
            val intent = Intent(ACTION_SHOW_TEXT).apply {
                putExtra(EXTRA_TEXT, text)
            }
            startActivity(intent)
        }
    }

    private fun readInput(): String? {
        val text = binding.inputText.text?.toString()?.trim().orEmpty()
        if (text.isEmpty()) {
            binding.errorText.setText(R.string.empty_error)
            binding.errorText.isVisible = true
            return null
        }
        binding.errorText.isVisible = false
        return text
    }

    companion object {
        const val EXTRA_TEXT = "extra_text"
        const val ACTION_SHOW_TEXT = "ru.glashiii.intentdemo.ACTION_SHOW_TEXT"
    }
}

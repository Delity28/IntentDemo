package ru.glashiii.intentdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.glashiii.intentdemo.databinding.ActivityTargetBinding

class TargetActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTargetBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTargetBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.rootContainer) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        val text = intent?.getStringExtra(MainActivity.EXTRA_TEXT).orEmpty()
        binding.resultText.text = getString(R.string.target_format, text)

        // У явного Intent мы action не задавали, у неявного он есть.
        // По component различить нельзя: Android заполняет его и для неявного.
        val isImplicit = intent.action == MainActivity.ACTION_SHOW_TEXT
        val component = intent.component?.shortClassName.orEmpty()

        binding.typeText.setText(if (isImplicit) R.string.type_implicit else R.string.type_explicit)
        binding.detailsText.text = if (isImplicit) {
            getString(R.string.details_implicit, intent.action, component)
        } else {
            getString(R.string.details_explicit, component)
        }
        val color = if (isImplicit) R.color.implicit_bg else R.color.explicit_bg
        binding.infoCard.setCardBackgroundColor(ContextCompat.getColor(this, color))
        binding.btnBack.setOnClickListener { finish() }
    }
}

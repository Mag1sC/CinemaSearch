package com.kazbekov.cinemasearch.detail_screen

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.doOnLayout
import androidx.core.view.marginBottom
import androidx.core.view.updateLayoutParams
import androidx.core.view.updatePadding
import com.google.android.material.snackbar.Snackbar
import com.kazbekov.cinemasearch.R
import com.kazbekov.cinemasearch.data.Movie
import com.kazbekov.cinemasearch.databinding.ActivityMovieDetailBinding

class MovieDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovieDetailBinding
    private var bottomSystemBarHeight = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        val systemBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        enableEdgeToEdge(
            statusBarStyle = systemBarStyle,
            navigationBarStyle = systemBarStyle
        )

        super.onCreate(savedInstanceState)

        binding = ActivityMovieDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        onBindExtra()
        setClickListeners()
        applyInsets()
    }

    private fun onBindExtra() {
        val movie: Movie? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.extras?.getParcelable(EXTRA_MOVIE, Movie::class.java)
        } else {
            intent.extras?.getParcelable(EXTRA_MOVIE)
        }

        movie?.let {
            binding.apply {
                toolbarLayout.title = resources.getString(it.title)
                detailsDescription.setText(it.description)
                detailsPoster.contentDescription = resources.getString(it.posterDescription)
                detailsPoster.setImageResource(it.poster)
            }
        } ?: {
            makeSnackbar(R.string.error_not_attached_movie)
        }
    }

    private fun setClickListeners() {
        with(binding) {
            fabShare.setOnClickListener {
                makeSnackbar(R.string.snackbar_on_share)
            }
        }
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )

            // Получаем высоту нижней системной панели, чтобы позже, когда будут доступны величины
            // views установить paddingBottom ScrollView. Это позволит прокручивать список выше
            // системной панели
            bottomSystemBarHeight = systemBars.bottom

            // Поднимаем fab над нижней системной панелью
            binding.fabShare.updateLayoutParams {
                this as ViewGroup.MarginLayoutParams
                bottomMargin = binding.fabShare.marginBottom + systemBars.bottom
            }

            insets
        }

        // В момент doOnLayout все величины уже высчитаны
        binding.root.doOnLayout {
            // Получаем marginBottom fab, чтобы учесть его и высоту самой кнопки
            val fabMargin = binding.fabShare.marginBottom

            binding.scrollView.updatePadding(
                bottom = bottomSystemBarHeight + fabMargin + binding.fabShare.height
            )
        }
    }

    private fun makeSnackbar(textRes: Int) {
        Snackbar.make(binding.root, textRes, Snackbar.LENGTH_SHORT).show()
    }

    companion object {
        const val EXTRA_MOVIE = "extra.movie"
    }
}
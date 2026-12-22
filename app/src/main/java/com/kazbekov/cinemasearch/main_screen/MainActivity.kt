package com.kazbekov.cinemasearch.main_screen

import android.content.Intent
import android.content.res.Configuration
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.PersistableBundle
import android.view.MenuItem
import android.view.animation.OvershootInterpolator
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.BundleCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.doOnLayout
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.navigation.NavigationBarView
import com.kazbekov.cinemasearch.R
import com.kazbekov.cinemasearch.data.Movie
import com.kazbekov.cinemasearch.data.MoviesWrapper
import com.kazbekov.cinemasearch.util.getMoviesSample
import com.kazbekov.cinemasearch.databinding.ActivityMainBinding
import com.kazbekov.cinemasearch.detail_screen.MovieDetailActivity
import com.kazbekov.cinemasearch.main_screen.list.MovieListAdapter
import com.kazbekov.cinemasearch.main_screen.list.TopSpacingDecoration
import com.kazbekov.cinemasearch.util.Logger

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var movieListAdapter: MovieListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        val systemBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        enableEdgeToEdge(
            statusBarStyle = systemBarStyle,
            navigationBarStyle = systemBarStyle
        )

        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )

            binding.topNav.setPadding(0, systemBars.top, 0, 0)
            if (resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT) {
                v.setPadding(systemBars.left, 0, systemBars.right, 0)
                binding.bottomNav.setPadding(0, 0, 0, systemBars.bottom)
            } else {
                // В landscape-ориентации bottomBar располагается слева
                binding.bottomNav.setPadding(systemBars.left, 0, 0, systemBars.bottom)
                v.setPadding(0, 0, 0, 0)
            }

            WindowInsetsCompat.CONSUMED
        }

        setOnMenuItemClickListeners()
        binding.root.doOnLayout {
            // Вызываем в doOnLayout так как нам нужны рассчитанные значения view
            animateTopPostersBar()
        }

        initMovieList(savedInstanceState)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        // Сохраняем сгенерированный при первом запуске dataset
        outState.putParcelable(KEY_ADAPTER_DATASET, MoviesWrapper(movieListAdapter.getItems()))
    }

    private fun setOnMenuItemClickListeners() {
        binding.topNav.setOnMenuItemClickListener {
            provideMenuItemClick(it)
        }
        (binding.bottomNav as NavigationBarView).setOnItemSelectedListener {
            provideMenuItemClick(it)
        }
    }

    private fun provideMenuItemClick(item: MenuItem) =
        when (item.itemId) {
            R.id.item_menu_feed -> {
                makeToast(R.string.button_feed)
                true
            }

            R.id.item_menu_settings -> {
                makeToast(R.string.button_settings)
                true
            }

            R.id.item_menu_my_movies -> {
                makeToast(R.string.button_my_movies)
                true
            }

            R.id.item_menu_recommendations -> {
                makeToast(R.string.button_recommendations)
                true
            }

            else -> false
        }

    private fun initMovieList(savedInstanceState: Bundle?) {
        movieListAdapter = MovieListAdapter(::provideMovieClick)
        binding.rvMovieList.apply {
            adapter = movieListAdapter
            layoutManager = LinearLayoutManager(
                context,
                LinearLayoutManager.VERTICAL,
                false
            )
            addItemDecoration(TopSpacingDecoration())
            setHasFixedSize(true)
        }

        val items: List<Movie>? = savedInstanceState?.let {
            BundleCompat.getParcelable(
                it,
                KEY_ADAPTER_DATASET,
                MoviesWrapper::class.java
            )?.movies
        }

        movieListAdapter.setItems(items ?: getMoviesSample())
    }

    /**
     * Метод обработки клика по карточке фильма
     * */
    private fun provideMovieClick(index: Int) {
        movieListAdapter.getItem(index)?.let {
            val intent = Intent(this@MainActivity, MovieDetailActivity::class.java).apply {
                putExtras(
                    Bundle().apply { putParcelable(MovieDetailActivity.EXTRA_MOVIE, it) }
                )
            }
            startActivity(intent)
        }
    }

    /**
     * Анимирует появление верхнего постер бара при создании экрана
     * */
    private fun animateTopPostersBar() {
        // Устанавливаем изначальные значения за пределами экрана
        binding.postersBar.translationX = -binding.postersBar.right.toFloat()
        binding.tvPosterSource.translationX = -binding.tvPosterSource.right.toFloat()

        val postersAnim = binding.postersBar.animate()
            .setDuration(500L)
            .translationX(0f)
            .setInterpolator(OvershootInterpolator())
            .setStartDelay(200L)

        val postersSourceAnim = binding.tvPosterSource.animate()
            .setDuration(500L)
            .translationX(0f)
            .setInterpolator(OvershootInterpolator())
            .setStartDelay(400L)

        postersAnim.start()
        postersSourceAnim.start()
    }


    private fun makeToast(message: CharSequence) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun makeToast(stringRes: Int) {
        makeToast(resources.getString(stringRes))
    }

    companion object {
        private const val KEY_ADAPTER_DATASET = "key.adapter.dataset"
    }
}
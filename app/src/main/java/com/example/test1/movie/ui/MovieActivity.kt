package com.example.test1.movie.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.test1.DAO.LocalDatabase
import com.example.test1.R
import com.example.test1.databinding.MovieListScreenBinding
import com.example.test1.movie.Repository.Repo_Impl
import com.example.test1.movie.adapter.MovieAdapter
import com.example.test1.movie.viewModel.MovieViewModel

class MovieActivity : AppCompatActivity() {

    private lateinit var movieviewmodel: MovieViewModel
    private lateinit var binding: MovieListScreenBinding
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set content view using DataBinding
        binding = DataBindingUtil.setContentView(this, R.layout.movie_list_screen)

        // Initialize ViewModel and Repository
        val dao = LocalDatabase.getDatabase(application).getMovieDao()
        val repository = Repo_Impl(dao)
        movieviewmodel = MovieViewModel()
        movieviewmodel.setRepository(repository)

        binding.viewmodel = movieviewmodel
        binding.lifecycleOwner = this

        // ✅ 1. Set up RecyclerView
        adapter = MovieAdapter()
        binding.movieRv.layoutManager = LinearLayoutManager(this)
        binding.movieRv.adapter = adapter

        // ✅ 2. Observe the movies LiveData
        movieviewmodel.movies.observe(this, Observer { movies ->
            adapter.setMovies(movies)
        })

        // Load existing movies
        movieviewmodel.loadMovies()

        // Add new movie on button click
        binding.addmoviebtn.setOnClickListener {
            movieviewmodel.insert()
            binding.addmovie.text?.clear()
        }

    }
}

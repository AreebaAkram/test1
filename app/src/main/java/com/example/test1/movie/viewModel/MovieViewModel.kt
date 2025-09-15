package com.example.test1.movie.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test1.movie.Repository.Repo_Impl
import com.example.test1.movie.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class MovieViewModel : ViewModel() {

    private lateinit var repository: Repo_Impl

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> = _movies

    val newmovie = MutableLiveData<String>()

    fun setRepository(repo: Repo_Impl) {
        repository = repo
    }

    fun insert() = viewModelScope.launch(Dispatchers.IO) {
        if (!::repository.isInitialized) return@launch

        val movie = Movie(name = newmovie.value ?: "")
        repository.InsertMovie(movie)
        loadMovies() // optionally refresh list
    }

    fun loadMovies() {
        if (!::repository.isInitialized) return

        viewModelScope.launch(Dispatchers.IO) {
            val movies = repository.getAllMovies()
            _movies.postValue(movies)
        }
    }
}

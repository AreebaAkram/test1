package com.example.test1.movie.Repository

import com.example.test1.movie.model.Movie

interface Repo_Interf {
    suspend fun getMovie(id : Int): Movie

    suspend fun getAllMovies(): List<Movie>

    suspend fun InsertMovie(movie: Movie)
}
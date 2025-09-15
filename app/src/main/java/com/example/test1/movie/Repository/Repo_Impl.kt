package com.example.test1.movie.Repository

import com.example.test1.DAO.MovieDao
import com.example.test1.movie.model.Movie

class Repo_Impl( private val movieDao: MovieDao): Repo_Interf{
    override suspend fun getMovie(id: Int): Movie {
        return movieDao.getMovieById(id)
    }
    override suspend fun getAllMovies(): List<Movie> {
        return movieDao.getAllMovies()
    }
    override suspend fun InsertMovie(movie: Movie) {
        movieDao.InsertMovie(movie)
    }


}
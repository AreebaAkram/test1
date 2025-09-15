package com.example.test1.DAO

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.test1.movie.model.Movie


@Dao
interface MovieDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun InsertMovie(movie: Movie)

    @Update
    suspend fun UpdateMovie(movie : Movie)


    @Query("SELECT * FROM Movies WHERE id = :id LIMIT 1 ")
    suspend fun getMovieById(id: Int): Movie

    @Query("SELECT * FROM Movies ORDER BY id ASC")
    fun getAllMovies(): List<Movie>


    @Query("DELETE FROM Movies WHERE id = :id")
    suspend fun deleteMovieById(id: Int)


}
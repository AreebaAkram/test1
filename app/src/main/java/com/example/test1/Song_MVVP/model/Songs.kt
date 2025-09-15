package com.example.test1.Song_MVVP.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "song")
data class Songs(
    @ColumnInfo(name = "title") var title: String,
    @ColumnInfo(name = "image") var image: String,
    @ColumnInfo(name = "artist") var artist: String,
    @PrimaryKey(autoGenerate = true) val id: Int = 0
)



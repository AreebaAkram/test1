package com.example.test1.Login.Model

import androidx.room.ColumnInfo
import androidx.room.Entity

@Entity(tableName = "Login", primaryKeys= ["email"])
data class Login(
    @ColumnInfo(name = "email") val email: String,
    @ColumnInfo(name = "password") val password: String
)
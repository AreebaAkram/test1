package com.example.test1.basics.lists.main

import com.example.test1.basics.lists.model.Movie

fun main() {
    println("Lists in kotlin")
    val movielist: MutableList<Movie> = mutableListOf(
        Movie(name = "ironman", price = 120),
        Movie(name = "abc", price = 900),
        Movie(name = "xyz", price = 890)
    )
//    val movielist: List<Movie> = arrayListOf(
//        Movie(name = "ironman", price = 120),
//        Movie(name = "abc", price = 900),
//        Movie(name = "xyz", price = 890)
//    )
//    For loop
    for (i in 0..movielist.size - 1) {
        println("i = $i")
        showmovie(movielist.get(i))

    }
//    This willl show all the list elements
    showmovie(movielist.get(movielist.size-1))

    arrayListOf(11, 22, 33, 44).forEach { it ->
        println("Number is -> $it")
    }
    movielist.forEach{movie -> showmovie(movie)}

//    For mutable list
    movielist.add(Movie(name = "nnn", price = 900))

//    While loop
    var index :Int = 0
    while (index < movielist.size){
        showmovie(movielist.get(index))
        index++
    }
}
//Functions
fun showmovie(movies : Movie){
    println("Name = ${movies.name}, price = ${movies.price}")
}
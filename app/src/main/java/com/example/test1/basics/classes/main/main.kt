package com.example.test1.basics.classes.main

import com.example.test1.basics.classes.model.Book
import java.util.Scanner

fun main(){
    println("Classes in Kotlin")
    val book1 : Book = Book("48 laws of power", "Robert Greene", 750)
    println(book1)

//    Named arguments
    val book2 : Book = Book(author = "Dale Carnegies", name = "How to win frnds & influence ppl", price = 450)
    println(book2)
    val usercreated :Book = createBook()
    display(usercreated)
}

//User Input
fun createBook():Book{
    val n : String
    val a : String
    val p : Int
    val sc : Scanner = Scanner(System.`in`)
    println("Enter Book name")
     n = sc.nextLine()
    println("Enter Author name")
    a = sc.nextLine()
    println("Enter Price")
    p = sc.nextLine().toInt()
    val newbook : Book = Book (name = n, author = a, price = p )
    return newbook
}
// Display fun
fun display(book : Book){
    println("Name : ${book.name}, Author : ${book.author}, Price : ${book.price}")
}
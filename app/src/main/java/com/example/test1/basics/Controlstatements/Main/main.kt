package com.example.test1.basics.Controlstatements.Main

import com.example.test1.basics.Controlstatements.Model.Person
import java.util.Scanner

fun main () {
    val PersonList: MutableList<Person> = mutableListOf(
        Person(name = "areeba", age = 20, BankNum = 78899),
        Person(name = "Yahfa", age = 23, BankNum = 7789),
        Person(name = "akbar", age = 30, BankNum = 235101),
    )
    println("Enter name to search for: ")
    val nametofind = Scanner(System.`in`).nextLine()
    var searchstate: Boolean = false
    for (i in 0..PersonList.size - 1) {
        if (PersonList.get(i).name == nametofind) {
            searchstate = true
        }
    }
    if (searchstate == true) {
        println("Person with name $nametofind is found")
    } else {
        println("Person with name $nametofind is not found")
    }
}

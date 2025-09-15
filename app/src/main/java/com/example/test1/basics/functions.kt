package com.example.test1.basics

fun main(){
    val a =10
    val b= 20
    println("Sum = ${sum(a,b)}")
    println(adult(20))
}
fun sum(x :Int, y:Int):Int{
    return x+y
}
fun adult(agee : Int):String{
    if (agee >19)
        return "Is adult"
    else{
        return "Not adult"
    }
}
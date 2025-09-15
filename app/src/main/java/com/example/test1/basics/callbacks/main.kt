package com.example.test1.basics.callbacks

data class Books(
    val name:String,
    val author : String,
    val price : Int
)
fun main(){
    val price = 200
    checkPrice(price = price, affordablecallback = {
        println("This book price is affordable")
    },
        notaffordablecallback = { println("Book is not affordable") })

    loadDataFromServer { data ->
        println("Loaded data: $data")
    }

    println("Loading data...")
}

fun checkPrice(price : Int,
               affordablecallback:() -> Unit,
               notaffordablecallback : () -> Unit ){
    if (price < 100){
        affordablecallback.invoke()
    }
    else{
        notaffordablecallback.invoke()
    }
}
fun loadDataFromServer(callback: (List<String>) -> Unit) {
    // Simulate loading data from a remote server
    Thread.sleep(8000)

    // Return some dummy data
    val data = listOf("John", "Jane", "Bob", "Alice")

    // Invoke the callback function with the loaded data
    callback.invoke(data)
}
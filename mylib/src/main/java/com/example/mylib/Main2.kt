package com.example.mylib

fun main() {
    val favoriteNumbers = intArrayOf(1,2,3,69,99)
    val hello = "Hello World!!"

    val evenNumbers = favoriteNumbers.filter { it % 2 == 0 }
    val lettersOnly = hello.filter { it.isLetter() }

    val stringList = listOf("Hello World", "Bye Bye!", "How it's going?")
    val intList = listOf(1,2,3,4,5,6,7,8,9,10)

    val filterStrings = stringList.myFilter { it.length > 10 }
    val filterInts = intList.myFilter { it % 2 == 0 }
    println(filterStrings)
    println(filterInts)

    val result = makeNetworkCall()
    println(result)
    when(result) {
        is Result.Success -> println("Success: ${result.data}")
        is Result.Failure -> println("Failure: ${result.error}")
    }
}

//Generic function
fun <T> List<T>.myFilter(predicate: (T) -> Boolean): List<T> {
    val result = mutableListOf<T>()
    for (element in this) {
        if (predicate(element)) {
            result.add(element)
        }
    }
    return result.toList()
}

sealed interface Result<out D,out E> {
    data class Success<D>(val data: D): Result<D,Nothing>
    data class Failure<E>(val error: E): Result<Nothing,E>
}

fun makeNetworkCall(): Result<Int, String> {
    return Result.Failure("Network Error")
}
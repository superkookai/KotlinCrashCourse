package com.example.mylib

import java.time.LocalDate
import kotlin.math.sqrt

fun main() {
    //Normal class
//    val rec1 = Rectangle(10f, 20f)
//    println("Rect1 diagonal: ${rec1.diagonal}, area: ${rec1.area}")
//
//    val rec2 = Rectangle(15f, 20f)
//    println("Rect2 diagonal: ${rec2.diagonal}, area: ${rec2.area}")
//
//    println("Max area: ${maxArea(rec1, rec2)}")

//    //Data class
//    val rec1 = Rectangle(10f, 20f)
//    val rec2 = Rectangle(10f, 20f)
//    println(rec1) //Data class print Human readable, Normal class print address
//    println(rec1)
//    println("Data Class comapare value ${rec1 == rec2}")
//
//    val rect3 = rec1.copy(
//        height = 3f
//    )
//    println(rect3)
//
//    val circle = Circle(radius = 3f)
//    println(circle.area)
//
//    //interface, abstract, open
//    println(sumAreas(rec1, rec2, rect3, circle))
//    printShapes(rec1, rec2, rect3, circle)

    //enum class
//    println(greetMe(Country.THAILAND))
//    for (country in Country.entries) {
//        println(country.code)
//    }

    //object class - singleton
    println(FixSizeSquare)
    printShapes(FixSizeSquare)
}



//fun maxArea(rect1: Rectangle, rect2: Rectangle): Float {
//    val area1 = rect1.area
//    val area2 = rect2.area
//    return maxOf(area1, area2)
//}

//Reference type
//class Rectangle(val width: Float, val height: Float) {
//    //Behaviors
//    val diagonal = sqrt(width * width + height * height)
//    val area = width * height
//}

fun sumAreas(vararg shapes: Shape): Double {
    return shapes.sumOf { it.area.toDouble() }
}

fun printShapes(vararg shapes: Shape) {
    for (shape in shapes) {
        val output = when (shape) {
            is Rectangle -> "Rectangle: ${shape.area}"
            is Circle -> "Circle: ${shape.area}"
            is FixSizeSquare -> "FixSizeSquare: ${shape.area}"
//            else -> null //no need for sealed
        }
        println(output)
    }
}

//Abstract Class - can have implemented methods and properties, cannot create instances
//abstract class Shape {
//    var count = 0
//    abstract val area: Float
//    abstract val circumference: Float
//
//    fun inc() {
//        count++
//    }
//}

//Can inherit, but cannot be abstract, can create instances,
// and subclasses can override 'open' methods/properties or
// use of superclass if not implement
//open class Shape {
//    var count = 0
//    open val area: Float = 0f
//    open val circumference: Float = 0f
//
//    fun inc() {
//        count++
//    }
//}

//Interface can only have the contract, no any implementing
//interface Shape {
//    val area: Float
//    val circumference: Float
//}


//sealed class can have constructor
//sealed class AnotherShape {
//    abstract val area: Float
//    abstract val circumference: Float
//}

//sealed use only inside 'your module' with ability of exhaustive check
sealed interface Shape {
    val area: Float
    val circumference: Float
}
data class Rectangle(val width: Float, val height: Float): Shape {
    //Behaviors
    val diagonal = sqrt(width * width + height * height)
    override val area = width * height
    override val circumference = 2 * (width + height)
}

data class Circle(val radius: Float): Shape {
    override val area: Float = (radius * radius * PI).toFloat()
    override val circumference: Float
        get() = (2 * PI * radius).toFloat()
    val diameter = radius * 2
}

const val PI = 3.141592653589793

//enum class, properties are constant, can have constructor, implementation
enum class Country(val code: String) {
    GERMANY("DE"),USA("US"),FRANCE("FR"),THAILAND("TH")
}

fun greetMe(country: Country) {
    return when(country) {
        Country.GERMANY -> println("Hallo")
        Country.USA -> println("Hello")
        Country.FRANCE -> println("Bonjour")
        Country.THAILAND -> println("สวัสดี")
    }
}

//object class = Singleton
//object FixSizeSquare: Shape {
//    override val area: Float
//        get() = 16f
//    override val circumference: Float
//        get() = 16f
//}

//same as data class, passed by value, can copy
data object FixSizeSquare: Shape {
    override val area: Float
        get() = 16f
    override val circumference: Float
        get() = 16f
}

object DateUtil {
    fun formatDate(date: LocalDate): String {
        return date.toString()
    }
}

//visibility -> private = inside that class only,
// protected = inside the class and subclasses, internal = module,
// no mention is public
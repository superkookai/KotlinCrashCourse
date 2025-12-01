package com.example.mylib

import java.io.File
import java.time.ZonedDateTime

fun main() {
    println("Hello")

    DateUtils.format(ZonedDateTime.now())

    val response = HttpStatus.NOT_FOUND
    println(response.toResponseString())

    HttpStatus.entries.forEach { println(it.name) }

    val result1 = NetworkResult.Success("Success")
    val result2 = NetworkResult.Success(data = "Success 2")

    //Anonymous class
    val specialSensor = object : Sensor("123456") {
        override val name: String
            get() = TODO("Not yet implemented")

        override fun startListening(onNewValues: (Float) -> Unit) {
            TODO("Not yet implemented")
        }
    }
    specialSensor.startListening { println(it) }


}

//All classes can have constructors

//Normal Class
class SessionStorage(
    private val file: File
) {
    var counter = 0
    fun save(value: String) {

    }

    //inner class - only context in this outer class
    //without keyword inner - it is nest class which cannot access outer class members
    inner class FileHelper {
        fun createFileIfNotExists() {
            if (!file.exists()) {
                file.createNewFile()
            }
        }
    }
}

//Normal class cannot be inherited (or extended)
//class SessionStorageFromMacOs: SessionStorage(
//    file = File("/tmp/sessions.txt")
//) {}

//Data Class - normally not need functionalities but can do anyway
//Data Class - override fun equals(), fun hashcode(), fun toString() by default
//override fun equals() -> to make data class compare instances by value
//data class cannot inherit (struct in Swift)
data class Person(
    val name: String,
    val birthday: String,
    val address: String
) {
    val age: Int
        get() {
            return 10
        }
}

//Singleton across the lifetime of the app - object class
//compare reference
//object can inherit abstract class or interface
object DateUtils: Sensor(sensorId = "4556") {
    fun format(datetime: ZonedDateTime): String {
        return ""
    }

    override val name: String
        get() = TODO("Not yet implemented")

    override fun startListening(onNewValues: (Float) -> Unit) {
        TODO("Not yet implemented")
    }
}

//same as data class, passed by value, can copy but Singleton as object class
//object can inherit abstract class or interface
data object DateUtils2: Sensor(sensorId = "6554") {
    fun format(datetime: ZonedDateTime): String {
        return ""
    }

    override val name: String
        get() = TODO("Not yet implemented")

    override fun startListening(onNewValues: (Float) -> Unit) {
        TODO("Not yet implemented")
    }
}

//limited set of values - enum class - Constants
enum class HttpStatus(val code: Int, val statusMessage: String) {
    OK(200, "OK"),
    BAD_REQUEST(400, "Bad Request"),
    NOT_FOUND(404, "Not Found"); //see stop with ;

    fun toResponseString(): String {
        return "Error $code: $statusMessage"
    }
}

//Not constants as enum class
sealed class NetworkResult(val code: Int) {
    data class Success(val data: String): NetworkResult(code = 200)
    data class Error(val throwable: Throwable): NetworkResult(code = 404)
    data object Empty: NetworkResult(code = 0)
}

//no constructor for interface
sealed interface NetworkResult2 {
    data class Success(val data: String): NetworkResult2
    data class Error(val throwable: Throwable): NetworkResult2
    data object Empty: NetworkResult2
}

//want to define child classes that have shared functionalities
//cannot define instances of abstract class, but child classes
//but this abstract class has constructor
abstract class Sensor(
    val sensorId: String
) {
    abstract val name: String
    abstract fun startListening(onNewValues: (Float) -> Unit)

    open fun stopListening() {
        //make default implementation
        //this function can be inherit or override
    }
}
//HeartRateSensor class need to implement all abstract members
//make HeartRateSensor to open class - so can inherit - normal class cannot inherited
open class HeartRateSensor: Sensor(sensorId = "12345") {
    override val name: String
        get() = "Heart Rate Tracker"

    override fun startListening(onNewValues: (Float) -> Unit) {
        TODO("Not yet implemented")
    }
}

//no need to override all members of parent class,
// because it's not inherited from abstract class
@CustomDeprecated
class CustomHeartRateSensor: HeartRateSensor() {
    override val name: String
        get() = "Custom Heart Rate Tracker"

    //not override fun startListening(onNewValues: (Float) -> Unit)
    //so inherit from parent class
}

//single value with normal validation
@JvmInline
value class Email(val email: String) {
    init {
        if (!email.contains("@")) {
            throw IllegalArgumentException("Invalid email address")
        }
    }
}

//mark to give info, eg. Deprecated
@Target(
    AnnotationTarget.CLASS,
    AnnotationTarget.CONSTRUCTOR
)
annotation class CustomDeprecated
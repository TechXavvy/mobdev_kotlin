package com.example.mobdev_kotlin

class Outer {
    val outerProperty: String = "Outer Property"

    //INNER CLASS
    inner class Nested {
        fun nestedFunction() {
            println("Nested Function")
            println(outerProperty)
        }
    }
}
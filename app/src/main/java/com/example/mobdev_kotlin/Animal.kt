package com.example.mobdev_kotlin

abstract class Animal(val name: String) {
    abstract fun makeSound()

    fun sleep() {
        println("$name is sleeping.")
    }
}
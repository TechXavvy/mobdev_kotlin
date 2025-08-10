package com.example.mobdev_kotlin

class Dog(name: String) : Animal(name), Swimmable {
    override fun makeSound() {
        println("$name dog barks.")
    }

    override fun swim() {
        println("$name dog is swimming.")
    }

}
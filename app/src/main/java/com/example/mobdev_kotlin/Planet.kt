package com.example.mobdev_kotlin

enum class Planet(val mass: Double, val radius: Double) {
    EARTH(mass = 5.972e24, radius = 6.371e6),
    MARS(mass = 6.39e23, radius = 3.389e6);

    fun surfaceGravity(): Double {
        val gravity = 6.74339e-11
        return gravity * mass / (radius*radius)
    }
}
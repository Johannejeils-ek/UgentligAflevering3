package com.example.lib

/* ----------- EXERCISE 5. ----------- */
open class Products(var name: String, var quantity: Int) {

    override fun toString(): String {
        return "Products(name='$name', quantity=$quantity)"
    }
}
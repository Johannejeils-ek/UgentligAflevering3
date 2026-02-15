package com.example.lib

/* ----------- EXERCISE 1. ----------- */

class Article(private val author: String, private val title: String) {

    override fun toString(): String {
        return "('$title' – af '$author')"
    }
}
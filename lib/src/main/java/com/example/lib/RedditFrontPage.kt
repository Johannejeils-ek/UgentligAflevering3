package com.example.lib

/* ----------- EXERCISE 3. ----------- */

class RedditFrontPage(private val posts: MutableList<RedditPost>) {

    fun showAll() {
        posts.forEach { println(it) }
    }

    fun deleteRedditPost(index: Int){
        posts.removeAt(index)
    }
}
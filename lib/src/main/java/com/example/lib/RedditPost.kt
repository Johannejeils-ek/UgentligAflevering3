package com.example.lib
import java.time.LocalDate

/* ----------- EXERCISE 2. ----------- */

class RedditPost(private val author: String, private val title: String) {

    private val postDate: LocalDate? = LocalDate.now()

    var _balance: Int = 1
        private set
    var balance: Int
        get() = _balance
        set(value) {
            if (value >= 0) {
                _balance = value
            } else {
                println("Balance cannot be negative")
            }
        }

    fun upvote() {
        balance += 1
    }

    fun downvote() {
        balance -= 1
    }




    override fun toString(): String {
        return "RedditPost(author='$author', title='$title', postDate=$postDate, _balance=$_balance)"
    }
}


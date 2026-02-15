package com.example.lib

fun main() {
    exercise1()

    exercise23()

    val wordList = mutableListOf("apple", "banana", "apple", "orange", "banana", "apple", "orange", "banana", "apple","banana", "apple", "orange", "banana","banana", "apple", "orange", "apple", "orange", "banana")
    exercise4(wordList)


    exercise5()
}

// Exercise 1.
fun exercise1() {
    val article1 = Article("Maja Lindholm", "Digitale fællesskaber i konstant bevægelse")
    val article2 = Article("Anders Bech", "Når algoritmer former vores virkelighed")
    val article3 = Article("Sofie Kragh", "Klimaansvar i praksis: mere end gode intentioner")
    val article4 = Article("Lars Winther", "Arbejdsliv efter kontoret: nye normer for fleksibilitet")
    val article5 = Article("Nadia Rahman", "Unge stemmer i den offentlige debat")
    // Chat brugt til at indhente fiktive artikler: https://chatgpt.com/c/698b4597-a2c0-832a-a262-20515d42d24d

    val allArticles: MutableList<String> = mutableListOf()

    allArticles.add(article1.toString())
    allArticles.add(article2.toString())
    allArticles.add(article3.toString())
    allArticles.add(article4.toString())
    allArticles.add(article5.toString())

    println(allArticles)
}


// Exercise 2.

fun exercise23() {
    val posts: MutableList<RedditPost> = mutableListOf(
        RedditPost("BlækPåFingrene", "Min nabo klager over støj – men det er ikke mig?"),
        RedditPost("KaffeOgKode", "Er det uhøfligt at rette folks grammatik i arbejdsmails?"),
        RedditPost("NatteUgle92", "Min chef siger jeg er for stille – men jeg laver mest arbejde?"),
        RedditPost("CykelKaos", "Blev råbt ad i myldretiden, fordi jeg brugte ringeklokken?")
    )
    // Chat brugt til at indhente fiktive reddit post: https://chatgpt.com/c/698b4597-a2c0-832a-a262-20515d42d24d

    posts[0].upvote()
    posts[1].apply {
        upvote()
        upvote()
        upvote()
    }
    posts[2].upvote()
    posts[3].apply {
        upvote()
        downvote()
        upvote()
    }

    val allRedditPost: MutableList<RedditPost> = mutableListOf()

    for (post in posts) {
        allRedditPost.add((post))
    }

    val allRedditPostSorted = allRedditPost.sortedBy { it._balance }

    println("Sorted posts:")
    allRedditPostSorted.forEach { post -> println(post) }


// Exercise 3.
    val postList = RedditFrontPage(posts)

    println("Show full List:")
    postList.showAll()

    postList.deleteRedditPost(3)
    println("Show full List again:")
    postList.showAll()
}


fun exercise4(wordList: MutableList<String>){
    val frequencyMap: MutableMap<String, Int> = HashMap() // Opretter et tomt kort (map), som kan ændres (MutableMap) med String som nøgle og Int som værdi
                                                          // Med HashMap() kan du tilføje nye ord og opdatere deres tælling.
    for (word in wordList) {  // Går igennem hvert ord i listen wordList
        var count = frequencyMap[word] // Henter antallet af forekomster af ordet word fra frequencyMap
        if (count == null) count = 0  // Hvis ordet ikke findes i kortet, sætter vi tælleren til 0
        frequencyMap[word] = count + 1  // Opdaterer kortet med ordet word og øger tælleren med 1
    }

    println(frequencyMap)


    //Kildehenvisning: https://stackoverflow.com/questions/64692293/how-to-count-number-of-occurences-of-items-in-an-array-in-kotlin
}

fun exercise5(){
    val productsList: MutableList<Products> = mutableListOf(
        Products("Nike AirForze One", 13),
        Products("Zara Kjole", 5),
        Products("Maanesten Øreringe", 8),
        Products("Ganni Bukser", 20),
        Products("Aya&Ida Drikkedunk", 2),
    )

    val productInventory = ProductInventory(productsList)

    productInventory.addProducts("Nike AirForze One", 5)
    productInventory.removeProducts("Ganni Bukser", 9)
    productInventory.displayInventory()
}

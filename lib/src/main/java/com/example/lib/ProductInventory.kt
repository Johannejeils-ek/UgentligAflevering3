package com.example.lib

/* ----------- EXERCISE 5. ----------- */
class ProductInventory(private val productsList: MutableList<Products>) {

    fun addProducts(productName: String, quantityAdd: Int) {
        productsList.forEach {
            if (it.name == productName) {
                it.quantity += quantityAdd
            }
        }
    }

    fun removeProducts(productName: String, quantityRemove: Int) {
        productsList.forEach {
            if (it.name == productName) {
                if (it.quantity <= quantityRemove) {
                    println("Cannot Remove $quantityRemove from $productName")
                } else {
                    it.quantity -= quantityRemove
                }

            }
        }
    }
    // vælge hvilket product der skal fjerndes på
    // og hvor meget der skal fjernes af det

    fun displayInventory() {
        productsList.forEach {
            println(it)
        }
    }

}


// Fordele ved Hashmap, kan man slå op i lige med det samme - har et problem da den kun har en value, hermed kan der ikke tilføjes FX en beskrivelse
// I normale lister, skal vi gå igennem den fulde liste, tager lang tid hvis listen er meget lang
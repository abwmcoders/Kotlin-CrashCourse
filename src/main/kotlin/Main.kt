fun main(args : Array<String>){
    // Var And Val
    val x: Float = 5f // 32 bit in size
    println(x)
    val y: Int = 10
    println(y)
    val z: Double = 12.90 // 64 bit in size
    println(z)
    val name = "Ben"
    println(name)
    var age = 56
    println(age)

    // Arithemetic
    // + : Pls sign
    // - : Minus sign
    // % : Modulo -> returns the reminder
    // * : Multiplication
    // / : Division

    println("Please enter a number: ")
    val input = readln().toIntOrNull() ?: 0
    // toIntOrNull() : Convert the user input into integer
    // ?: Assign zero to the value if the user enters a non number value
    // input!!: Nullable instance of a variable
    // ?.inc : ensures the number is not null and perform the action
    println("Entered number is $input")

    //10 .. 20
    val favoriteNumbers = intArrayOf(1,2,3,4,5)
    println(favoriteNumbers[0])

    // reverse a string
    val reverse = readln()
    val finalString = buildString {
        for(i in reverse.lastIndex downTo 0){
            append(reverse[i])
        }
    }
    println(finalString)
    reversal(string = finalString)
    finalString.reversed()

    // Lamda function
    val letter = "abcdefgh45536ij90klmnop"
    val lettersOnly = letter.filter {
        it.isLetter()
    }

    println(lettersOnly)

    val favoritesNumber = intArrayOf(1,2,3,4,5)
    val evenNumber = favoritesNumber.filter { it % 2 == 0 }
    println(evenNumber)
}

fun reversal(string: String) {
    val finalString = buildString {
        for (i in string.lastIndex downTo 0) {
            append(string[i])
        }
    }
    println(finalString)
}

// String.reversal: make the function an extension
// this: will be used to access the string its called
//! Example
fun String.reversed() {
    val finalString = buildString {
        for (i in this@reversed.lastIndex downTo 0) {
            append(this@reversed[i])
        }
    }
    println(finalString)
}

// function overloading

fun fromLast(string:String) : String {
    val finalString = buildString {
        for (i in string.lastIndex downTo 0) {
            append(string[i])
        }
    }
    return finalString
}

//fun fromLast(number: Int): Int {
//    return number.toString().reversed().toInt()
//}


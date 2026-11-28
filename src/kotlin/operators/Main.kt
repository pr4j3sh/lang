fun main(args: Array<String>) {
    println("${2 + 3}")
    println("${2 * 3}")
    println("${2 / 3}")
    println("${2 % 3}")
    // support x++ and x+=1

    println("${2 > 3}")
    println("${2 < 3}")
    println("${2 <= 3}")
    println("${2 >= 3}")
    println("${2 == 3}")
    println("${2 != 3}")
    println("${false && true}")
    println("${false || true}")

    var name: String? = "Jane"
    println(name?.length) // use '?' for values that can be null, just like we do in js, returns value or null, known as Elvis operator

    var sum: String? = "whoa"

    sum = null
    println(sum!!.length) // prints exception, crashes if null
}

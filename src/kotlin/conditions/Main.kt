fun main(args: Array<String>) {
    var ans = if (true) true else false
    println(ans)
    ans =
        if (true) {
            println("some text")
            true
        } else {
            println("some text")
            false
        }

    println(ans)
}

fun main() {
    //1
    println(isPositive(12))

    //2
    println(isEven(7))

    //3
    println(getFirstNameElement(listOf("apple", "banana", "orange", "pineapple")))

    //4
    val words = listOf("cat", "umbrella", "hat", "kangaroo")
    val longWords = words.filter { it.length > 4 }
    println(longWords) // Output: ["umbrella", "kangaroo"]

    //5
    repeatOperation(4){
        println("hello")
    }

    //6
    println(randomString(5))
}

//1
fun isPositive(number: Int):Boolean{
    return number > 0
}

//2
fun isEven(n: Int): Boolean = n % 2 == 0

//3
fun <T> getFirstNameElement(list: List<T>): T? {
    return list[0]
}

//5
fun repeatOperation(n: Int,block : () -> Unit){
    for(i in 1..n){
        block()
    }
}

//6
val randomString: (Int) -> String = {length ->
    buildString {
        repeat(length){
            append(('a'..'z').random())
        }
    }
}

//7
fun <T> findDuplicates(list : List<T>) : List<T>{
    return list.filter{it !in list}
}

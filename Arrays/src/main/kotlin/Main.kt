fun main(args: Array<String>) {
//    An array is a container that holds a fixed number of values of the same type.
//Each element has an index, starting at 0.
//Arrays in Kotlin are type-safe, but we can use Array<Any> if we need mixed types.

//    size of array is fixed
//    val names = arrayOf("John", "Peter", "Jan")
//    println("The size of the array is ${names.size}")
//    names[0] = "Ali"

//    val numbers = arrayOf(1,2,3,4,5)
//    for(i in numbers){
//        println(i)
//    }
//    println("First element is ${names[0]}")

//    challenge
//    var numbers = arrayOf(10,200,3,40,5)
//    val max = maxNumber(arrayOf(10, 200, 3, 40, 5))
//    val min = minNumber(arrayOf(10, 200, 3, 40, 5))
val max = maxMiNNumber(arrayOf(20,40,50,60,100), true)
    val min = maxMiNNumber(arrayOf(20,40,50,60,100), false)
    println("The max number is $max")
    println("The min number is $min")
}
//fun maxNumber(numbers: Array<Int>): Int {
//    var maxNum = numbers[0]
//    for(number in numbers) {
//        if(number > maxNum){
//            maxNum = number
//        }
//    }
//    return maxNum
//}
//fun minNumber(numbers: Array<Int>): Int {
//    var minNum = numbers[0]
//    for(num in numbers) {
//        if(num < minNum){
//            minNum = num
//        }
//    }
//    return minNum
//}

fun maxMiNNumber(numbers: Array<Int>, searchMax: Boolean): Int {
    var maxNum = numbers[0]
    if (searcMax) {
        for (num in numbers) {
            if (num > maxNum) {
                maxNum = num
            }
        }
        return maxNum
    } else {
        var minNum = numbers[0]
        for (num in numbers) {
            if (num < minNum) {
                minNum = num
            }
        }
        return minNum
    }
}
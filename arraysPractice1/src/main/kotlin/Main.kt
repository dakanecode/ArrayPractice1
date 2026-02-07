
fun main(args: Array<String>) {
//    Exercise 1: Sum of Array Elements
    val sum = sumOfElementsInAnArray(arrayOf(1, 2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20))
    println(sum)
}
fun sumOfElementsInAnArray(number:Array<Int>): Int {
    var sum = 0
    for(num in number){
        sum +=num

    }
    return sum
}
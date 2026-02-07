import javax.swing.plaf.IconUIResource

fun main(args: Array<String>) {
    val total = numbers(1,2,3,4,5,6,7,8,9,9,8,7,6,5,6,1,9,10)
    println("The total num of even numbers is: $total")

}

fun numbers(vararg nums: Int): Int {
    var count = 0
    for (num in nums){

        if (num % 2 == 0){
            println(num)
            count++
//            println(count)
        }else continue

    }
    return count
}
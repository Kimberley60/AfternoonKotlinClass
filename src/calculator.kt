
import java.util.Scanner

fun main() {
    var x = Scanner(System.`in`)
    println("Enter first number")
    val num1 = x.nextInt()

    println("Enter second number")
    val num2 = x.nextInt()

    println("Choose an operation (+,-,*,/):")
    val operator = readln()

    val result = when(operator){
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> num1 / num2
        else -> "Invalid Operator"

    }
    println("Result: $result")
}
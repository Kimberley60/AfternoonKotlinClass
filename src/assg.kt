import java.util.Scanner
import kotlin.time.Clock

//A simple kotlin program that allows a teacher enter
//the marks of a student then the program determines
//the grade using a when statement

fun main() {

    var student = Scanner(System.`in`)
    println("Enter marks(0-100)")
    var marks = student.nextInt()

    if (marks in 0..100){
        println(" Enter marks between 0 and 100")
    }
    var grade = when(marks){
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        in 50..59 -> "D"
        else -> "Invalid input"
    }
    println("The grade is: $grade")
}
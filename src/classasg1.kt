import java.awt.SystemTray
import java.util.Scanner

fun main() {
    var x = Scanner(System.`in`)

    println("Enter Username:")
    var username = readln()

    println("Enter password:")
    var password = x.nextInt()

    if (username == "admin" && password == 1234){
        println("Login successful")

    }
    else{
        println("invalid credetials")

    }



}
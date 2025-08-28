fun main() {

    //Standard-library functions/Inbuilt Functions
    var number = Math.sqrt(81.0)
    println("The squareroot is $number")

    student()
    device()
    employee(firstname = "Kimberley", age = 25, salary = 80000.0)
    employee(firstname = "James", age = 30, salary = 80000.0)
    employee(firstname = "Kelvin", age = 27, salary = 80000.0)
    employee(firstname = "Joy", age = 34, salary = 80000.0)
}



//User-Defined Functions
fun student(){
    println("Kimberley")
}


//Parameters/Variable and Arguments/value

fun device(){
    println("Laptop")
}


fun employee(firstname : String,age : Int, salary: Double){
    println("$firstname $age $salary" )
}
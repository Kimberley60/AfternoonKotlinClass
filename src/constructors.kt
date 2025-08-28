class Dog(var name: String, var breed: String, var age: Int ){

}


fun main() {
    var dog1 = Dog("Bob", "German Shepherd", 3)
    println(dog1.name)


    var dog2 = Dog("Tito", "Sioberian", 6)
    println(dog2.name)
}
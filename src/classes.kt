class Person(){
    var name: String = ""
    var height: Double = 0.0
    var weight: Double = 0.0
    var age: Int = 0

    fun intro(){
        println("Hello my name is $name and I am $age years old")
    }
}

class Car(){
    var brand: String = ""
    var model: String = ""
    var year: Int = 0

    fun carInfo(){
        println("Car brand: $brand, Model: $model, Year: $year")
    }
}

fun main(){
    // First Person object
    val person1 = Person()
    person1.name = "Lewis"
    person1.height = 54.5
    person1.weight = 50.5
    person1.age = 23

    // Second Person object
    val person2 = Person()
    person2.name = "Sarah"
    person2.height = 60.0
    person2.weight = 55.0
    person2.age = 21

    // Car object
    val car1 = Car()
    car1.brand = "Toyota"
    car1.model = "Corolla"
    car1.year = 2020

    // Print outputs
    person1.intro()
    println("Height: ${person1.height}, Weight: ${person1.weight}")

    person2.intro()
    println("Height: ${person2.height}, Weight: ${person2.weight}")

    car1.carInfo()
}
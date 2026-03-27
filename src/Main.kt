fun main(){
    //Variables-are containers for storing values
    //val-used to declare variables that are unchangeable
    //var-used to declare variables that will change
    val first_name = "Mary"
    println(first_name)
    var age = 20
    println(age)
    //reassign a variable value
    age = 17
    println(age)
    //display strings and variables
    println("hello my name is "+ first_name)
    println("i am "+age +" years old")
    //string interpolation $variable
    println("hello my name is $first_name")
    println("i am $age years old")
}
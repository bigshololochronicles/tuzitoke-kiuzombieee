fun main(){
    println("hello from main function")
    //calling the function
    greet()
    display_details( first_name = "Nigger", age = 17)
    display_details( first_name = "White boy", age = 21)
    var result=addtwoNumbers( x = 20, y = 45)
    println(result)
    println(addtwoNumbers( x = 30, y = 78))
    println(multiply(a=20, b=30))

}
//our function
fun greet(){
    println("Hello good afternoon")
}
//function with multiple parameters
fun display_details(first_name: String,age: Int) {
    println("Name is $first_name and I am $age years old")
}
//function with return keyword
fun addtwoNumbers(x: Int, y: Int): Int{
    return x+y
}
//shorter syntax for return
fun multiply(a: Int, b: Int)=a*b



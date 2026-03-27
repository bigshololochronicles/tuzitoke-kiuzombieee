fun main (){
    print("what is your name:")
    var course =readLine()
    println("What are you learning")
    var name = readLine()
    println("Hello, good afternoon $name !")
    println("$course is really interesting")
    //ask user for two numbers and print the sum
    print("enter first number")
    var num1=readln().toIntOrNull() ?:0
    print("enter second number")
    var num2=readln().toIntOrNull() ?:0
    var sum=num1+num2
    println("the sum of $num1 and $num2 is $sum ")
}
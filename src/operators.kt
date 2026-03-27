//arithmetic operators + ,-,*,/,%
//addition +
fun main(){
    var x: Int=30
    var y: Int=50
    println("the sum of $x and $y is ${x+y}")
    //division /
    println("$y divide by $x is ${y/x}")
    //modulus % -remainder of division
    println("$y modulus $x is ${y%x}")
    //increment ++
    ++x
    println(x)
    //decrement --
    --y
    println(y)
    //logical operations and &&, or || ,not !
    //and-returns true if both statements are true
    var a=5
    println(a>3 && a<10)
    println(a<3 && a<10)
    //or || -returns true if one statement is false
    println(a<3 || a<10)
    //not !-returns the reverse
    println(!(a<3))
    //assignment operators =,+=
    a+=10 //x=x+10
    println(a)
    //null safety operators
    //?.-safe call
    //?:-elvis operator- returns the right-hand value
    //if the left-hand value is null
    //!!-not-null assertion-converts a value to a
    //not-null type
}


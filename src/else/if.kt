/*
else if-used to test another condition
if (condition1){
//block of code to be executed if condition1 is true
}
else{
block of code to be executed if both conditions are false
}
*/
//ask user for marks thn prints the grade
fun main() {
    print("enter your marks:")
    var marks = readln().toIntOrNull() ?: 0
    if (marks in 90..100) {
        println("GRADE A")
    } else if (marks > 80) {
        println("GRADE B")
    } else if (marks > 70) {
        println("GRADE C")
    } else if (marks > 60) {
        println("GRADE D")
    } else {
        println("fail")
    }
}

fun main(){
    var num=readln().toIntOrNull() ?:0
    when(num){
        1 -> println("Today is monday")
        2 -> println("Today is tuesday")
        3 -> println("Today is wednesday")
        4 -> println("Today is thursday")
        5 -> println("Today is friday")
        6 -> println("Today is saturday")
        7 -> println("Today is sunday")
        else -> println("Invalid num, enter a num between 1-7")
    }
    //A program that asks user for marks then prints the grade
    print("Enter marks to print grade: ")
    var marks=readln().toIntOrNull() ?:0
    when{
        marks in 90..100 -> println("Grade A")
        marks>=80 -> println("Grade B")
        marks>=70 -> println("Grade C")
        marks>=60 -> println("Grade D")
        else -> println("fail")
    }
}
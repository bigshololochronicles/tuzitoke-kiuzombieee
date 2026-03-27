fun main(){
    /*
    for (item in collection){
    //code to execute item
    }
     */
    //loop through a list
    var students=listOf("jane","mark","Kelvin","Janan")
    println(students)
    for (x in students){
        println(x)
    }
    //loop through an array
    var fruits=arrayOf("apple","orange","banana")
    for(fruit in fruits){
        println(fruit)
    }
    //loop through a range start..stop
    for(y in 20..26){
        println(y)
    }
    for (z in 'a'..'e'){
        println(z)
    }
}
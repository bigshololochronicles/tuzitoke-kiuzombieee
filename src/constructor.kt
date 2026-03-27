class Student(val name: String,
              val age: Int,
              val course: String,){
    fun info(){
        println("stundent name is $name,age:$age ,course:$course")
    }
}

fun main(){
    //create an object
    val student1 = Student(name ="james", age=17, course="MIT")
    student1.info()
    //create another object


}
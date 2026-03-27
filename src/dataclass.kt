data class User(
    val name: String,
    val age: Int,
    val email: String,){
    fun user_data(){
        println("Name: $name, Age: $age, and useremail: $email")
    }
}
fun main() {
    //create an object
    val user1=User(name="ryan", age=17,email="ryan@gmail.com")
    user1.user_data()
    println(user1)
    //copy()
    val user2=user1.copy("goshodo",email="mark@gmail.com")
    println(user2)
}
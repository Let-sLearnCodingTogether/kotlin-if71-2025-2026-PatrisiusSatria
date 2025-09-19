fun main() {
    val isLoggedIn = true

    if(isLoggedIn || (5 / 0 == 0)) {
        println("User Has Access")
    }else {
        println("Access Denied")
    }
}
fun main(){
    val likes = 41

    val lastDigit = likes % 10
    val lastTwoDigits = likes % 100

    val word = if (lastTwoDigits == 11) {
        "людям"
    } else if (lastDigit == 1) {
        "человеку"
    } else {
        "людям"
    }

    println("Понравилось $likes $word")
}
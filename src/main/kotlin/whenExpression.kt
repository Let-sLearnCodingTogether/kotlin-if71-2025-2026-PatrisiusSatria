fun main() {
    val finalExam = 'A'

    when (finalExam) {
        'A' -> println("Lulus")
        'B' -> println("Lulus Juga")
        'C' -> println("Bisa Lulus")
        else  ->  {
            println("Lulus")
        }

    }

    when {
        finalExam == 'A' || finalExam == 'B'  -> println("Lulus")
        finalExam == 'C' -> println("Ya bisa lulus")
        else -> println("Tidak Lulus")
    }

    val grade = 75
    var predikat = 'E'
    when {
        grade >= 80 -> predikat == 'A'
        grade < 80  && grade >= 70 -> predikat == 'B'
        grade < 70  && grade >= 60 -> predikat == 'C'
        grade < 60  && grade >= 50 -> predikat == 'D'
        else -> predikat == 'E'

    }
}
fun main() {
    val hari : Array<String> = arrayOf("senin","selasa","rabu","kamis",
        "jumat","sabtu","minggu")

    println("jumlah hari : ${hari.size}")
    println("Hari 1 : ${hari[0]}")
    println("Hari 7 : ${hari[6]}")
    hari.set(4,"Jum'at Barokah")
    println(hari[4])
}
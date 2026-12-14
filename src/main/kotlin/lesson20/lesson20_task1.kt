package lesson20

fun main() {
    val greetUser: (String) -> String = { username ->
        "С наступающим Новым Годом, $username!"
    }

    println(greetUser("Дмитрий"))
}

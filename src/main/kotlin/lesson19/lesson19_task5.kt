package lesson19

private const val PERSON_COUNT = 5

enum class Gender(val displayName: String) {
    MALE("мужской"),
    FEMALE("женский"),
}

class Person(val name: String, val gender: Gender)

fun main() {
    println("Введите имя, затем пол на отдельной строке.")
    println("Доступные значения пола: мужской, женский.")

    val people = mutableListOf<Person>()

    while (people.size < PERSON_COUNT) {
        println("Имя человека №${people.size + 1}:")
        val name = readlnOrNull()?.trim() ?: return
        if (name.isEmpty()) {
            println("Имя не должно быть пустым.")
            continue
        }

        println("Пол:")
        val input = readlnOrNull()?.trim()?.lowercase() ?: return
        val gender = Gender.entries.find { it.displayName == input }
        if (gender == null) {
            println("Неизвестное значение. Введите «мужской» или «женский».")
            continue
        }

        people.add(Person(name, gender))
    }

    println("Картотека:")
    for (person in people) {
        println("${person.name}: ${person.gender.displayName}")
    }
}

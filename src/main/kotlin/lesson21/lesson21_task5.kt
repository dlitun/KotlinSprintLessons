package lesson21

fun Map<String, Int>.maxCategory(): String? {
    // При равном опыте maxByOrNull выбирает первую запись в порядке обхода.
    val bestSkill = entries.maxByOrNull { it.value }
    return bestSkill?.key
}

fun main() {
    val skills = linkedMapOf("Сила" to 80, "Ловкость" to 95, "Интеллект" to 95)
    val noSkills = emptyMap<String, Int>()

    println("Лучший навык: ${skills.maxCategory()}")
    println("Лучшая категория без навыков: ${noSkills.maxCategory() ?: "не найдена"}")
}

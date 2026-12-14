package lesson21

import java.io.File
import kotlin.io.path.createTempFile

fun File.prependWord(word: String) {
    val normalizedWord = word.trim().lowercase()
    require(normalizedWord.isNotEmpty() && normalizedWord.none { it.isWhitespace() }) {
        "Передайте одно непустое слово."
    }

    val oldContent = if (exists()) readText() else ""
    writeText("$normalizedWord\n$oldContent")
}

fun main() {
    val dictionary = createTempFile("dictionary-", ".txt").toFile()
    dictionary.deleteOnExit()

    dictionary.writeText("книга\nкошка")
    dictionary.prependWord("ДОМ")
    dictionary.prependWord("САД")

    print(dictionary.readText())
}

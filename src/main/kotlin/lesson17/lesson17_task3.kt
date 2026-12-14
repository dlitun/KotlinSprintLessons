package lesson17

class Folder(name: String, fileCount: Int, val isSecret: Boolean) {
    val name: String = name
        get() = if (isSecret) "скрытая папка" else field

    val fileCount: Int = fileCount
        get() = if (isSecret) 0 else field
}

fun main() {
    val secretFolder = Folder("Документы", 42, isSecret = true)
    val publicFolder = Folder("Фотографии", 120, isSecret = false)

    println("${secretFolder.name}: ${secretFolder.fileCount}")
    println("${publicFolder.name}: ${publicFolder.fileCount}")
}

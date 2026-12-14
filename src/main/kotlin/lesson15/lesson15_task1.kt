package lesson15

interface Flyable {
    fun fly()
}

interface Swimmable {
    fun swim()
}

class CrucianCarp : Swimmable {
    override fun swim() {
        println("Карась плавает в пруду.")
    }
}

class Seagull : Flyable {
    override fun fly() {
        println("Чайка летит над морем.")
    }
}

class Duck : Flyable, Swimmable {
    override fun fly() {
        println("Утка летит над озером.")
    }

    override fun swim() {
        println("Утка плавает по озеру.")
    }
}

fun main() {
    val carp = CrucianCarp()
    val seagull = Seagull()
    val duck = Duck()

    carp.swim()
    seagull.fly()
    duck.fly()
    duck.swim()
}

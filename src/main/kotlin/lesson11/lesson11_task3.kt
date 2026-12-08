package lesson11

class Room(
    var cover: String,
    var title: String,
    val participants: MutableList<Participant> = mutableListOf(),
) {
    fun addMember(participant: Participant) {
        participants.add(participant)
    }

    fun updateMemberStatus(name: String, newStatus: String) {
        for (participant in participants) {
            if (participant.name == name) {
                participant.status = newStatus
                return
            }
        }
    }
}

class Participant(
    val avatar: String,
    val name: String,
    var status: String,
)

fun main() {
    val room = Room("cover.jpg", "Изучаем Kotlin")

    val participant1 = Participant(
        "avatar1.jpg",
        "Дмитрий",
        "Микрофон выключен"
    )

    val participant2 = Participant(
        "avatar2.jpg",
        "Анна",
        "Разговаривает"
    )

    room.addMember(participant1)
    room.addMember(participant2)

    room.updateMemberStatus("Дмитрий", "Разговаривает")

    println(room.title)

    for (participant in room.participants) {
        println("${participant.name}: ${participant.status}")
    }
}
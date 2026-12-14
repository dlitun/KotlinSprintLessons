package lesson22

class MainScreenViewModel {
    data class MainScreenState(
        val data: String? = null,
        val isLoading: Boolean = false,
    )

    var mainScreenState = MainScreenState()
        private set

    fun loadData() {
        mainScreenState = mainScreenState.copy(data = null, isLoading = false)
        println("Нет данных: $mainScreenState")

        mainScreenState = mainScreenState.copy(isLoading = true)
        println("Загрузка: $mainScreenState")

        mainScreenState = mainScreenState.copy(data = "Данные сервера", isLoading = false)
        println("Данные получены: $mainScreenState")
    }
}

fun main() {
    val viewModel = MainScreenViewModel()
    viewModel.loadData()
}

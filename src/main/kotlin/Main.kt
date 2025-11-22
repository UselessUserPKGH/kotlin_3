import kotlin.system.exitProcess

fun main() {
    val pizzaPeter = PizzaPeter(
        175.0, 241.5,
        167.5, 215.0
    )
    val pizzaMoscow = PizzaMoscow(
        215.0, 250.5,
        180.5, 240.0
    )
    val pizzaMinsk = PizzaMinsk(
        210.0, 230.0,
        180.0, 280.0
    )
    var currentPizzaCity: PizzaCity

    while (true) {
        println("Добрый день! Выберите город")
        println("1. Москва \n2. Санкт-Петербург \n3. Минск\n0. Выход")

        when (readln()) {
            "1" -> currentPizzaCity = pizzaMoscow
            "2" -> currentPizzaCity = pizzaPeter
            "3" -> currentPizzaCity = pizzaMinsk
            "0" -> break
            else -> {
                println("ОШИБКА")
                continue
            }
        }
        println()

        println("Выберите пиццу:")
        println("1. Неаполитанская пицца\n2. Римская пицца\n3. Сицилийская пицца\n4. Тирольская пицца\n0. Показать статистику")

        selectPizza(currentPizzaCity)
    }
}

private fun selectPizza(currentPizzaCity: PizzaCity) {
    when (readln()) {
        "1" -> {
            currentPizzaCity.neapolitanPizzaSale()
            selectAddService(currentPizzaCity, "neapolitan")
        }
        "2" -> {
            currentPizzaCity.romanPizzaSale()
            selectAddService(currentPizzaCity, "roman")
        }
        "3" -> {
            currentPizzaCity.sicilianPizzaSale()
            selectAddService(currentPizzaCity, "sicilian")
        }
        "4" -> {
            currentPizzaCity.tyroleanPizzaSale()
            selectAddService(currentPizzaCity, "tyrolean")
        }
        "0" -> currentPizzaCity.showStatistic()
        else -> {
            println("ОШИБКА")
            exitProcess(1)
        }
    }
    println()
}

fun selectAddService(currentPizzaCity: PizzaCity, pizzaType: String) {
    if (currentPizzaCity is Drink && currentPizzaCity is CheckPhoto && currentPizzaCity is Sauce){
        currentPizzaCity.sauceSale()
        currentPizzaCity.drinkSale(pizzaType)
        currentPizzaCity.showCheckPhoto()
    } else {
        when (currentPizzaCity) {
            is CheckPhoto -> currentPizzaCity.showCheckPhoto()
            is Drink -> currentPizzaCity.drinkSale(pizzaType)
        }
    }
}
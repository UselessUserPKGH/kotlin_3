class PizzaMinsk(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto, Drink, Sauce {
    override fun showStatistic() {
        println("Продано сицилийской пиццы: $sicilianPizzaCount")
        println("Продано римской пиццы: $romanPizzaCount")
        println("Продано неаполитанской пиццы: $neapolitanPizzaCount")
        println("Продано тирольской пиццы: $tyroleanPizzaCount")

        println("Общая прибыль $: ${neapolitanPizzaCount * neapolitanPizzaPrice + romanPizzaCount * romanPizzaPrice +
                sicilianPizzaCount * sicilianPizzaPrice + tyroleanPizzaCount * tyroleanPizzaPrice + coffeeProfitMinsk -
                discountSumMinsk + sauceProfitCheese + sauceProfitTomato}")
        println("Показано чеков: $shownCheckMinsk")
        println("Сумма скидок $: $discountSumMinsk")
        println("Продано кофе: $soldCoffeeMinsk")
        println("Прибыль от кофе $: $coffeeProfitMinsk")
        println("Продано соусов: $soldSauce")
        println("Прибыль от соусов $: сырный - $sauceProfitCheese, томатный - $sauceProfitTomato")
    }
    override fun drinkSale(pizzaType: String) {
        println("Хотите кофе?")
        println("1. Конечно\n2. Нет, спасибо")
        if (readln() == "1") {
            soldCoffeeMinsk++
            coffeeProfitMinsk += 3.0
            println("Цена: 3$")
        }
        println()
    }
    override fun showCheckPhoto() {
        println("У вас есть фото чека?")
        println("1. Да\n2. Нет")
        if (readln() == "1") {
            shownCheckMinsk++
            discountSumMinsk += 0.7
            println("Вы получаете скидку 0.7$")
        }
    }

    override fun sauceSale() {
        println("Хотите соус?")
        println("1. Конечно\n2. Нет, спасибо")
        if (readln() == "1"){
            soldSauce++
            println()
            println("Какой соус?")
            println("1. Сырный (1,5$)\n2. Томатный (1$)")
            println()
            if (readln() == "1") { sauceProfitCheese += 1.5 }
            else { sauceProfitTomato += 1.0 }
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Вы получили неаполитанскую пиццу из Минска")
        println()
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Вы получили римскую пиццу из Минска")
        println()
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Вы получили сицилийскую пиццу из Минска")
        println()
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Вы получили тирольскую пиццу из Минска")
        println()
    }
}
class PizzaPeter(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), Drink {
    override fun showStatistic() {
        println("Продано сицилийской пиццы: $sicilianPizzaCount")
        println("Продано римской пиццы: $romanPizzaCount")
        println("Продано неаполитанской пиццы: $neapolitanPizzaCount")
        println("Продано тирольской пиццы: $tyroleanPizzaCount")

        println("Общая прибыль $: ${neapolitanPizzaCount * neapolitanPizzaPrice + romanPizzaCount * romanPizzaPrice +
                sicilianPizzaCount * sicilianPizzaPrice + tyroleanPizzaCount * tyroleanPizzaPrice + coffeeProfit}")
        println("Продано кофе: $soldCoffee")
        println("Прибыль от кофе $: $coffeeProfit")
        if (coveragePeter == 0) {
            println("Охват акции: 0% / 0%")
        } else {
            println("Охват акции: ${soldCoffee * 100 / coveragePeter}% / ${(coveragePeter - soldCoffee) * 100 / coveragePeter}%")
        }
        println()

        val pizzaAndCoffeeSold = neapolitanPizzaCountCoffee + romanPizzaCountCoffee + sicilianPizzaCountCoffee + tyroleanPizzaCountCoffee
        if (pizzaAndCoffeeSold != 0) {
            println(
                "К какой пицце чаще всего покупают кофе:\n" +
                        "\tНеаполитанская: $neapolitanPizzaCountCoffee, (${neapolitanPizzaCountCoffee * 100 / pizzaAndCoffeeSold}%)\n" +
                        "\tРимская: $romanPizzaCountCoffee, (${romanPizzaCountCoffee * 100 / pizzaAndCoffeeSold}%)\n" +
                        "\tСицилийская: $sicilianPizzaCountCoffee, (${sicilianPizzaCountCoffee * 100 / pizzaAndCoffeeSold}%)\n" +
                        "\tТирольская: $tyroleanPizzaCountCoffee, (${tyroleanPizzaCountCoffee * 100 / pizzaAndCoffeeSold}%)"
            )
        } else {
            println(
                "К какой пицце чаще всего покупают кофе:\n" +
                        "\tНеаполитанская: $neapolitanPizzaCountCoffee, (0%)\n" +
                        "\tРимская: $romanPizzaCountCoffee, (0%)\n" +
                        "\tСицилийская: $sicilianPizzaCountCoffee, (0%)\n" +
                        "\tТирольская: $tyroleanPizzaCountCoffee, (0%)"
            )
        }
    }

    override fun drinkSale(pizzaType: String) {
        coveragePeter++
        println("Хотите кофе?")
        println("1. Конечно\n2. Нет, спасибо")
        if (readln() == "1") {
            soldCoffee++
            coffeeProfit += 3.0
            println("Цена: 3$")

            when (pizzaType) {
                "neapolitan" -> neapolitanPizzaCountCoffee++
                "roman" -> romanPizzaCountCoffee++
                "sicilian" -> sicilianPizzaCountCoffee++
                "tyrolean" -> tyroleanPizzaCountCoffee++
            }
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Вы получили неаполитанскую пиццу из Санкт-Петербурга")
        println()
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Вы получили римскую пиццу из Санкт-Петербурга")
        println()
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Вы получили сицилийскую пиццу из Санкт-Петербурга")
        println()
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Вы получили тирольскую пиццу из Санкт-Петербурга")
        println()
    }
}

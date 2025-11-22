class PizzaMoscow(
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto {
    override fun showStatistic() {
        println("Продано сицилийской пиццы: $sicilianPizzaCount")
        println("Продано римской пиццы: $romanPizzaCount")
        println("Продано неаполитанской пиццы: $neapolitanPizzaCount")
        println("Продано тирольской пиццы: $tyroleanPizzaCount")

        println("Общая прибыль $: ${neapolitanPizzaCount * neapolitanPizzaPrice + romanPizzaCount * romanPizzaPrice +
                sicilianPizzaCount * sicilianPizzaPrice + tyroleanPizzaCount * tyroleanPizzaPrice - discountSum}")
        println("Показано чеков: $shownCheck")
        println("Сумма скидок $: $discountSum")
        if (coverageMoscow == 0) {
            println("Охват акции: 0% / 0%")
        } else {
            println("Охват акции: ${shownCheck * 100.0 / coverageMoscow}% / ${(coverageMoscow - shownCheck) * 100.0 / coverageMoscow}%")
        }
    }
    override fun showCheckPhoto() {
        coverageMoscow++
        println("У вас есть фото чека?")
        println("1. Да\n2. Нет")
        if (readln() == "1") {
            shownCheck++
            discountSum += 0.7
            println("Вы получаете скидку 0.7$")
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Вы получили неаполитанскую пиццу из Москвы")
        println()
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Вы получили римскую пиццу из Москвы")
        println()
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Вы получили сицилийскую пиццу из Москвы")
        println()
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Вы получили тирольскую пиццу из Москвы")
        println()
    }
}
abstract class PizzaCity(
    val neapolitanPizzaPrice: Double, val romanPizzaPrice: Double,
    val sicilianPizzaPrice: Double, val tyroleanPizzaPrice: Double
) {
    var neapolitanPizzaCount = 0
    var romanPizzaCount = 0
    var sicilianPizzaCount = 0
    var tyroleanPizzaCount = 0

    var shownCheck = 0
    var discountSum = 0.0

    var soldCoffee = 0
    var coffeeProfit = 0.0

    var coverageMoscow = 0
    var coveragePeter = 0

    var neapolitanPizzaCountCoffee = 0
    var romanPizzaCountCoffee = 0
    var sicilianPizzaCountCoffee = 0
    var tyroleanPizzaCountCoffee = 0

    var soldCoffeeMinsk = 0
    var coffeeProfitMinsk = 0.0
    var shownCheckMinsk = 0
    var discountSumMinsk = 0.0
    var soldSauce = 0
    var sauceProfitCheese = 0.0
    var sauceProfitTomato = 0.0

    abstract fun neapolitanPizzaSale()
    abstract fun romanPizzaSale()
    abstract fun sicilianPizzaSale()
    abstract fun tyroleanPizzaSale()
    abstract fun showStatistic()
}
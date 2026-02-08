import kotlin.math.roundToInt

fun main(){
    val purchasePrice: Int = 15000
    val isVipClient: Boolean = true

//    Вычисляем стоимость покупки с учетом скидки, зависящей от суммы покупки
    val totalPrice = if (purchasePrice > 1_000 && purchasePrice < 10_000) {
        (purchasePrice - 100).toDouble()
    }
    else if (purchasePrice > 10_000) {
        purchasePrice * 0.95
    }
    else purchasePrice.toDouble()

//    Выводим в консоль округленную стоимость покупки с учетом скидки постоянным покупателям
    println("Стоимость покупки составит " + (if (isVipClient) (totalPrice * 0.99).roundToInt()
            else totalPrice.roundToInt()) + " руб.")
}
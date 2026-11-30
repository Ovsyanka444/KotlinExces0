package exes.OrderStatusSystem

//Система статусов заказа
fun main() {
    val order0 = Order()

    order0.changeOrderStatus(OrderStatus.PROCESSING)
    order0.get_status_history()
    order0.cancelOrder()
    order0.get_status_history()
}
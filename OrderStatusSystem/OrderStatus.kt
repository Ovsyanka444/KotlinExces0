package exes.OrderStatusSystem

enum class OrderStatus(private val status: String) {
    NEW("New order"), PROCESSING("Processing order"), SHIPPED("Shipping order"),
    DELIVERED("Delivered order"), CANCELED("Canceled order");

    fun canBeCanceled() = status != DELIVERED.status || status != CANCELED.status
}
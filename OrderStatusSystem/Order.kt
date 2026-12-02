package exes.OrderStatusSystem

data class Order(private val loremIpsum: Boolean? = null) {
    private var counter: Int = 1
    private var status: OrderStatus = OrderStatus.NEW
    private val orderStatusHistory: MutableList<OrderStatus> = mutableListOf()

    init {
        orderStatusHistory.add(status)
    }

    fun changeOrderStatus(newStatus: OrderStatus) {
        if (this.status != newStatus) {
            println("Previous status(${this.status}) was changed to new status($newStatus)")
            this.status = newStatus
            orderStatusHistory.add(this.status)
        }
    }

    fun getStatus() = status

    fun get_status_history() {
        for (status in orderStatusHistory) {
            println("$counter. $status")
            ++counter
        }
        counter = 1
    }

    fun cancelOrder() {
        this.status = OrderStatus.CANCELED
        orderStatusHistory.add(this.status)
    }
}
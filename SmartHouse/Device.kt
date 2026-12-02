package exes.SmartHouse

abstract class Device(private val deviceName: String, protected var currentState: Boolean): Controllable {
    override fun turnOn() {
        currentState = true
    }

    override fun turnOff() {
        currentState = false
    }

    override fun switch() {
        currentState != currentState
    }

    fun getName(): String = this.deviceName
}
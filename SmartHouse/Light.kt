package exes.SmartHouse

class Light(deviceName: String, currentState: Boolean): Device(deviceName, currentState) {
    override fun turnOn() {
        super.turnOn()
        println("Свет включен")
    }

    override fun turnOff() {
        super.turnOff()
        println("Свет выключен")
    }

    override fun switch() {
        super.switch()
        if (super.currentState) println("Свет влючен")
        else println("Свет выключен")
    }
    constructor(): this("Свет", false)
}
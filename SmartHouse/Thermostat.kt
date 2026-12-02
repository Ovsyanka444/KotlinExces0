package exes.SmartHouse

class Thermostat(deviceName: String, currentState: Boolean, private val neededTemperature: Double): Device(deviceName,currentState) {
    override fun turnOn() {
        super.turnOn()
        println("Термостат включен. Вскоре температуре в комнате будет равна $neededTemperature градусов Цельсия")
    }

    override fun turnOff() {
        super.turnOff()
        println("Термостат выключен")
    }

    override fun switch() {
        super.switch()
        if (super.currentState) println("Термостат включен. Вскоре температуре в комнате будет равна $neededTemperature градусов Цельсия")
        else println("Термостат выключен")
    }
    constructor(neededTemperature: Double): this("Термостат", false, neededTemperature)
}
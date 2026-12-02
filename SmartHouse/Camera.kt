package exes.SmartHouse

class Camera(deviceName: String, currentState: Boolean): Device(deviceName, currentState) {
    private val storage: MutableList<String> = mutableListOf()
    private var counter: Int = 1

    override fun turnOn() {
        super.turnOn()
        println("Камера пишет")
    }

    override fun turnOff() {
        if (super.currentState) {
            println("Камера выключена. Запись добавлена в хранилище")
            storage.add("video_$counter.mp4")
            ++counter
            super.turnOff()
        }
        else println("Камера выключена")
    }

    override fun switch() {
        //**Д-о-д-е-л-а-т-ь***
    }
}
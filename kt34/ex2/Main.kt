package com.example.kt34.ex2

import kotlinx.serialization.*
import kotlinx.serialization.json.*
import java.io.File

@Serializable
data class Contact(val name: String, val phone: String, var email: String?)

fun saveContacts(contacts: List<Contact>, source: File) {
    try {
        source.writeText(Json{prettyPrint = true}.encodeToString(contacts))
    } catch (e: java.io.FileNotFoundException) {println("Файл не найден: $e")}
}

fun getContacts(source: File): List<Contact>? {
    try {
        return Json.decodeFromString<List<Contact>?>(source.readText())?.onEach { it.email = it.email ?: "Не указан" }
    } catch (e: java.io.FileNotFoundException) {
        println("Файл не найден: $e")
        return null
    }
}

fun main() {
    val source: File = File("C:\\Users\\sms17\\IdeaProjects\\main_kt\\src\\main\\resources\\contacts.json")

    val contacts = listOf(
        Contact("Алекс", "+79991112233", "alex@mail.com"),
        Contact("Мария", "+79994445566", null),
        Contact("Иван", "+79997778899", "ivan@mail.com")
    )
    saveContacts(contacts, source)
    println(getContacts(source))
}
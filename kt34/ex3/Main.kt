package com.example.kt34.ex3

import kotlinx.serialization.*
import kotlinx.serialization.json.*
import java.io.File

@Serializable
data class Task(var id: Int, val action: String)

//Этап 9. Мини-проект
//Вариант А: «Менеджер задач с JSON-сохранением»
fun main() {
    var id_counter: Int = 1
    val task_list: MutableList<Task> = mutableListOf()
    val source: File = File("C:\\Users\\sms17\\IdeaProjects\\main_kt\\src\\main\\resources\\tasks.json")

    while (true) {
        println("Tasks manager. (1) - Create tasks | (2) - Clear all tasks | (3) - Display tasks | (4) - Exit")

        var choice: Int? = readln().toIntOrNull()
        while (choice == null) {
           print("Invalid input. Please try again: ")
           choice = readln().toIntOrNull()
        }

        when (choice) {
            1 -> {
                while (true) {
                    print("Task(0 to exit): ")
                    val task = Task(id_counter, readln())
                    if (task.action == "0") {
                        println("Done")
                        break
                    }
                    task_list.add(task)
                    ++id_counter

                    try {
                        source.writeText(Json{prettyPrint = true}.encodeToString(task_list))
                    } catch (e: java.io.FileNotFoundException) {println("File not found: $e")}
                }
            }
            2 -> {
                try {
                    source.writeText("")
                    println("Done")
                } catch (e: java.io.FileNotFoundException) {println("File not found: $e")}
            }
            3 -> {
                try {
                    Json.decodeFromString<List<Task>>(source.readText()).forEach { println("ID: ${it.id} - Action: ${it.action}") }
                } catch (e: java.io.FileNotFoundException) {println("File not found: $e")}
                catch (oe: Exception) {println("File is empty: $oe")}
            }
            4 -> break
            else -> println("Invalid input")
        }
    }
}
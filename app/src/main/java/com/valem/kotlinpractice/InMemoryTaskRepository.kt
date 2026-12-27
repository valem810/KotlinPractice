package com.valem.kotlinpractice

class InMemoryTaskRepository (initial: List<Task>) : TaskRepository {
    private val tasks =  initial.associateBy { it.id }.toMutableMap()

    override fun findById(id: Int): Task? = tasks[id]
    override fun save(task: Task){
        tasks[task.id] = task
    }
}
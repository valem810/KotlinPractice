package com.valem.kotlinpractice

interface TaskRepository {
    fun findById(id: Int): Task?
    fun save(task: Task)
}
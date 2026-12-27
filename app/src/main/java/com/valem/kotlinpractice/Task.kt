package com.valem.kotlinpractice

data class Task(
    val id: Int,
    val title: String,
    val completed: Boolean = false
)

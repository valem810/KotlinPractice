package com.valem.kotlinpractice

enum class CompleteResult {
    COMPLETED,NOT_FOUND, ALREADY_COMPLETED
}

class CompleteTaskUseCase(
    private val repository: TaskRepository,
    ){
    operator fun invoke(id: Int): CompleteResult{
        val task = repository.findById(id) ?: return CompleteResult.NOT_FOUND

        if(task.completed){
            return CompleteResult.ALREADY_COMPLETED
        }

        repository.save(task.copy(completed = true ))
        return CompleteResult.COMPLETED
    }
}
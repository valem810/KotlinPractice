package com.valem.kotlinpractice

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import org.junit.Test

class CompleteTaskUseCaseTest {
    private class FakeTaskRepository(initial: List<Task>): TaskRepository{
        private val tasks = initial.associateBy { it.id }.toMutableMap()
        var saveCalls = 0
            private set

        override fun findById(id: Int): Task? = tasks[id]

        override fun save(task: Task){
            tasks[task.id]= task
            saveCalls++
        }
    }

    @Test
    fun completesPendingTest(){
        val original = Task(1, "Study")
        val repository = FakeTaskRepository(listOf(original))
        val useCase = CompleteTaskUseCase(repository)

        val result = useCase(1)

        assertEquals(CompleteResult.COMPLETED, result)
        assertEquals(original.copy(completed = true), repository.findById(1))
        assertFalse(original.completed)
        assertEquals(1, repository.saveCalls)
    }
    @Test fun missingTaskDoesNotSave() {
        val repository = FakeTaskRepository(emptyList())
        val useCase = CompleteTaskUseCase(repository)

        assertEquals(CompleteResult.NOT_FOUND, useCase(99))
        assertEquals(0, repository.saveCalls)
    }

    @Test fun alreadyCompletedTaskDoesNotSaveAgain() {
        val repository = FakeTaskRepository(listOf(Task(1, "Study", true)))
        val useCase = CompleteTaskUseCase(repository)

        assertEquals(CompleteResult.ALREADY_COMPLETED, useCase(1))
        assertEquals(0, repository.saveCalls)
    }

}
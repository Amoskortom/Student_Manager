package com.example.studentmanagement.data

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.studentmanagement.models.Student

class StudentViewModel : ViewModel() {

    private val _students = mutableStateListOf<Student>()

    val students: List<Student> = _students

    fun addStudent(student: Student) {
        _students.add(student)
    }

    fun deleteStudent(student: Student) {
        _students.remove(student)
    }

    fun updateStudent(updatedStudent: Student) {
        val index = _students.indexOfFirst {
            it.id == updatedStudent.id
        }
        if (index != -1) {
            _students[index] = updatedStudent
        }
    }

    fun getStudentById(id: String): Student? {
        return _students.find { it.id == id }
    }

    fun generateId(): String {
        val next = _students.size + 1
        return "STU${next.toString().padStart(3, '0')}"
    }
}

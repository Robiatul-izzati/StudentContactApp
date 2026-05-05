package com.example.studentcontactapp.database.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.studentcontactapp.database.entity.StudentEntity

@Dao
interface StudentDao {

    @Insert
    suspend fun insert(student: StudentEntity)

    @Update
    suspend fun update(student: StudentEntity)

    @Delete
    suspend fun delete(student: StudentEntity)

    @Query("SELECT * FROM students")
    fun getAll(): LiveData<List<StudentEntity>>

    @Query("SELECT * FROM students")
    suspend fun getAllOnce(): List<StudentEntity>
}
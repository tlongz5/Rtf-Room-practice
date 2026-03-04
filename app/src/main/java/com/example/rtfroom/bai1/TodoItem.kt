package com.example.rtfroom.bai1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class TodoItem(
    val userId: Int,
    @PrimaryKey val id: Int,
    val title:String,
    val completed:Boolean
)

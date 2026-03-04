package com.example.rtfroom.bai2

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey val id:String,
    val title:String,
    val price:Double,
    val image:String,
    val isFavorite:Boolean
)

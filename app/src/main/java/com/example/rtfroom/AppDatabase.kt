package com.example.rtfroom

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.rtfroom.bai1.TodoDao
import com.example.rtfroom.bai1.TodoItem
import com.example.rtfroom.bai2.Product
import com.example.rtfroom.bai2.ProductDao

@Database(entities = [TodoItem::class,
    Product::class], version = 2)
abstract class AppDatabase: RoomDatabase() {
    abstract fun todoDao(): TodoDao
    abstract fun productDao(): ProductDao
    companion object {
        const val DATABASE_NAME = "database"
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DATABASE_NAME
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
package com.example.myshopapp_clean.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myshopapp_clean.data.local.dao.CartDao
import com.example.myshopapp_clean.data.local.dao.WishlistDao
import com.example.myshopapp_clean.data.local.entity.CartEntity
import com.example.myshopapp_clean.data.local.entity.WishlistEntity


@Database(
    entities = [CartEntity::class, WishlistEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase(){
    abstract fun cartDao(): CartDao
    abstract fun wishlistDao(): WishlistDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun get(context: Context): AppDatabase {
            return INSTANCE ?:synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "shop_db"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }

}
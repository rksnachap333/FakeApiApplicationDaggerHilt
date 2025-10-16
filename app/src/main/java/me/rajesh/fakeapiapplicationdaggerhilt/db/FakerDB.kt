package me.rajesh.fakeapiapplicationdaggerhilt.db

import androidx.room.Database
import androidx.room.RoomDatabase
import me.rajesh.fakeapiapplicationdaggerhilt.models.Product


@Database(entities = [Product::class], version = 1, exportSchema = false)
abstract class FakerDB: RoomDatabase() {

    abstract fun getFakerDao(): FakerDAO
}
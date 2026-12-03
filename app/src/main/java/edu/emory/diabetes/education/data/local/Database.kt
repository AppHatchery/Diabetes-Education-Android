package edu.emory.diabetes.education.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import edu.emory.diabetes.education.data.local.dao.CustomFoodDao
import edu.emory.diabetes.education.data.local.entities.CustomFoodEntity

@Database(
    entities = [
        CustomFoodEntity::class
    ],
    version = 5
)
abstract class Database : RoomDatabase() {
    abstract val customFoodDao: CustomFoodDao

    companion object {
        const val DB_NAME = "diabetes_repo"
    }
}

val MIGRATION_3_4 = object : Migration(3, 4) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("DROP TABLE IF EXISTS InsulinCalculatorEntity")
    }
}

val MIGRATION_4_5 = object : Migration(4, 5) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("DROP TABLE IF EXISTS ChapterEntity")
        db.execSQL("DROP TABLE IF EXISTS ChapterSearchEntity")
    }
}

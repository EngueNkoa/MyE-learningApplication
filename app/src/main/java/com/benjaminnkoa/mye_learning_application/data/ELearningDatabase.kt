package com.benjaminnkoa.mye_learning_application.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [DownloadedLesson::class, ProgressEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ELearningDatabase : RoomDatabase() {
    abstract fun downloadDao(): DownloadDao
    abstract fun progressDao(): ProgressDao
}
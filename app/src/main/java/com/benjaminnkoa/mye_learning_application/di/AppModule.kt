package com.benjaminnkoa.mye_learning_application.di

import android.content.Context
import androidx.room.Room
import com.benjaminnkoa.mye_learning_application.data.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirebaseFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ELearningDatabase =
        Room.databaseBuilder(
            context,
            ELearningDatabase::class.java,
            "elearning_db"
        ).build()

    @Provides
    @Singleton
    fun provideDownloadDao(db: ELearningDatabase): DownloadDao = db.downloadDao()

    @Provides
    @Singleton
    fun provideProgressDao(db: ELearningDatabase): ProgressDao = db.progressDao()
}

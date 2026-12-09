package com.norbertotaveras.rm_android.di.modules

import com.norbertotaveras.rm_android.data.repository.character.CharactersRepositoryImpl
import com.norbertotaveras.rm_android.domain.character.repository.CharactersRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun provideCharactersRepository(
        implementation: CharactersRepositoryImpl
    ): CharactersRepository
}

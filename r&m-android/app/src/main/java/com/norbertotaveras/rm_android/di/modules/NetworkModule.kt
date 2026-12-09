package com.norbertotaveras.rm_android.di.modules

import com.norbertotaveras.rm_android.data.remote.character.CharactersRemoteDataSource
import com.norbertotaveras.rm_android.data.remote.character.CharactersRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkModule {
    @Binds
    @Singleton
    abstract fun provideCharactersRemoteDataSource(
        implementation: CharactersRemoteDataSourceImpl
    ): CharactersRemoteDataSource
}

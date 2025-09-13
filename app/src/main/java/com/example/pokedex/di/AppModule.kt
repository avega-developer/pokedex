package com.example.pokedex.di

import android.content.Context
import com.example.pokedex.data.remote.PokemonDataSource
import com.example.pokedex.data.repository.PokemonRepositoryImpl
import com.example.pokedex.domain.repository.PokemonRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Singleton
    @Provides
    fun provideContext(@ApplicationContext context: Context): Context {
        return context
    }

    @Singleton
    @Provides
    fun providePokemonRepository(pokemonDataSource: PokemonDataSource): PokemonRepository {
        return PokemonRepositoryImpl(pokemonDataSource)
    }
}
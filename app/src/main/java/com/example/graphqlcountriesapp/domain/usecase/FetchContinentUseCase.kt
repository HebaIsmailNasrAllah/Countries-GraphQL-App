package com.example.graphqlcountriesapp.domain.usecase

import com.example.graphqlcountriesapp.domain.repo.CountryRepo
import com.example.graphqlcountriesapp.utils.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import src.main.graphql.ContinentFetchingQuery

class FetchContinentUseCase(private val repo: CountryRepo) {
    operator fun invoke(): Flow<NetworkResult<ContinentFetchingQuery.Data>> = flow {
        emit(NetworkResult.Loading())
        val result = repo.getContinents()
        when (result.isSuccess) {
            true -> emit(NetworkResult.Success(result.getOrThrow()))
            false -> emit(NetworkResult.Error(result.exceptionOrNull()?.message))
        }
    }.catch {
        emit(NetworkResult.Error(it.message))
    }.flowOn(Dispatchers.IO)
}
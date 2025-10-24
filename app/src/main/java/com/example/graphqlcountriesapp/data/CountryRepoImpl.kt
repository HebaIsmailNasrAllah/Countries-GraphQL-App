package com.example.graphqlcountriesapp.data

import com.apollographql.apollo.ApolloClient
import com.example.graphqlcountriesapp.domain.repo.CountryRepo
import src.main.graphql.ContinentFetchingQuery

class CountryRepoImpl (private val client: MyApolloClient = MyApolloClient): CountryRepo {
    override suspend fun getContinents(): Result<ContinentFetchingQuery.Data> {
        return try {
            val response = client.apolloClient.query(ContinentFetchingQuery()).execute()
            response.data?.let {
                Result.success(it)
            } ?: run {
                Result.failure(Exception(response.exception))
            }
        }catch (e: Exception){
            Result.failure(e)
        }
    }
}
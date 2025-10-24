package com.example.graphqlcountriesapp.domain.repo

import src.main.graphql.ContinentFetchingQuery

interface CountryRepo {
    suspend fun getContinents(): Result<ContinentFetchingQuery.Data>
}
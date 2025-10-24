package com.example.graphqlcountriesapp.data

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.network.okHttpClient
import okhttp3.OkHttpClient

object MyApolloClient {
    private val okHttp = OkHttpClient.Builder().build()
    val apolloClient = ApolloClient.Builder()
        .serverUrl("https://countries.trevorblades.com/graphql")
        .okHttpClient(okHttp)
        .build()
}
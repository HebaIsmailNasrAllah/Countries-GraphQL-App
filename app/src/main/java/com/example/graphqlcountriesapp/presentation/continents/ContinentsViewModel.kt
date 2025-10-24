package com.example.graphqlcountriesapp.presentation.continents

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.graphqlcountriesapp.domain.usecase.FetchContinentUseCase
import com.example.graphqlcountriesapp.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import src.main.graphql.ContinentFetchingQuery

class ContinentsViewModel(private val useCase: FetchContinentUseCase) : ViewModel(){
    private val _continents = MutableStateFlow<List<ContinentFetchingQuery.Continent>>(emptyList())
    val data: StateFlow<List<ContinentFetchingQuery.Continent>> = _continents

    fun getAllContinents(){
        viewModelScope.launch {
            val result = useCase.invoke()
            result.collect { it ->
                when(it){
                    is NetworkResult.Error -> Log.i("TAG", "ERROR__getAllContinents: ${it.data} ")
                    is NetworkResult.Success -> Log.i("TAG", "SUCCESS__getAllContinents: ${it.data} ")
                    is NetworkResult.Loading ->Log.i("TAG", "LOADING__getAllContinents: ${it} ")
                }

            }
        }

    }
}

class VMFactory(private val useCase: FetchContinentUseCase): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ContinentsViewModel(useCase) as T
    }
}
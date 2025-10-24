package com.example.graphqlcountriesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.graphqlcountriesapp.data.CountryRepoImpl
import com.example.graphqlcountriesapp.domain.usecase.FetchContinentUseCase
import com.example.graphqlcountriesapp.presentation.continents.ContinentsViewModel
import com.example.graphqlcountriesapp.presentation.continents.VMFactory
import com.example.graphqlcountriesapp.ui.theme.GraphQlCountriesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val provider = VMFactory(FetchContinentUseCase(CountryRepoImpl()))
        val viewModel = ViewModelProvider(this, provider)[ContinentsViewModel::class.java]
        viewModel.getAllContinents()
        setContent {
            GraphQlCountriesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GraphQlCountriesAppTheme {
        Greeting("Android")
    }
}
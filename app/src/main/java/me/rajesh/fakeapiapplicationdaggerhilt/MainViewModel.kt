package me.rajesh.fakeapiapplicationdaggerhilt

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import me.rajesh.fakeapiapplicationdaggerhilt.models.Product
import me.rajesh.fakeapiapplicationdaggerhilt.repository.ProductRepository
import javax.inject.Inject


@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository : ProductRepository
) : ViewModel() {

    val productLiveData : LiveData<List<Product>>
        get() = repository.products

    init {
        getProducts()
    }

    private fun getProducts() {
        viewModelScope.launch {
            repository.getProducts()
        }
    }
}

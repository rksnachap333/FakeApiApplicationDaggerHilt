package me.rajesh.fakeapiapplicationdaggerhilt.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import me.rajesh.fakeapiapplicationdaggerhilt.db.FakerDB
import me.rajesh.fakeapiapplicationdaggerhilt.models.Product
import me.rajesh.fakeapiapplicationdaggerhilt.retrofit.FakerAPI
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val fakerAPI: FakerAPI,
    private val fakerDB: FakerDB
) {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>>
        get() = _products

    suspend fun getProducts(){
        val result = fakerAPI.getProducts()
        if(result.isSuccessful && result.body() != null){
            fakerDB.getFakerDao().addProducts(result.body()!!)
            _products.postValue(result.body())
        }
    }
}
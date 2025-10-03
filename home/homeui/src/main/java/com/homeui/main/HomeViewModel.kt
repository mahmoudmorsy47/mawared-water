package com.homeui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coredomain.util.DataState
import com.homedomain.model.AddToCartModel
import com.homedomain.model.CartIdModel
import com.homedomain.model.DefaultAddressModel
import com.homedomain.model.MinAmountModel
import com.homedomain.model.ProductsModel
import com.homedomain.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository
) : ViewModel() {

    var lat: String? = null
    var lng: String? = null
    var userId: Int? = null
    var cityId = 0
    var cartId: Int? = null
    var totalPrice = 0.0
    var totalCount = 0

    init {
        getMinAmount()
    }

    private val _minAmountResponse =
        MutableStateFlow<DataState<MinAmountModel>>(DataState.Idle)
    val minAmountResponse = _minAmountResponse.asStateFlow()

    private fun getMinAmount() {
        viewModelScope.launch {
            homeRepository.getMinAmount().collectLatest {
                _minAmountResponse.emit(it)
            }
        }
    }


    private val _addressResponse =
        Channel<DataState<DefaultAddressModel>>()
    val addressResponse = _addressResponse.receiveAsFlow()

    fun getDefaultAddress() {
        viewModelScope.launch {
            homeRepository.getDefaultAddress().collectLatest {
                _addressResponse.send(it)
            }
        }
    }

    private val _cartIdResponse =
        Channel<DataState<CartIdModel>>()
    val cartIdResponse = _cartIdResponse.receiveAsFlow()

    fun getIdOfCart() {
        viewModelScope.launch {
            homeRepository.getCartId(userId).collectLatest {
                _cartIdResponse.send(it)
            }
        }
    }

    private val _productsResponse = MutableStateFlow<DataState<ProductsModel>>(DataState.Idle)
    val productsResponse = _productsResponse.asStateFlow()

    fun getProducts() {
        viewModelScope.launch {
            homeRepository.getProducts(lat, lng, cartId).collectLatest {
                _productsResponse.emit(it)
            }
        }
    }

    private val _addToCartResponse = Channel<DataState<AddToCartModel>>()
    val addToCartResponse = _addToCartResponse.receiveAsFlow()

    fun addToCart(
        productId: Int, amount: String, mathType: String
    ) {
        viewModelScope.launch {
            homeRepository.addToCart(
                cityId,
                userId ?: 0,
                productId,
                amount,
                cartId,
                lat ?: "",
                lng ?: "",
                mathType
            ).collectLatest {
                _addToCartResponse.send(it)
            }
        }
    }

}
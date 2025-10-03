package com.homedata.repo_impl

import com.coredata.remote.safeApiCall
import com.homedata.remote.HomeEndPoint
import com.homedomain.model.OrderRequest
import com.homedomain.repository.HomeRepository
import javax.inject.Inject


class HomeRepositoryImpl @Inject constructor(
    private val homeEndPoint: HomeEndPoint
) : HomeRepository {

    override suspend fun getProducts(lat: String?, lng: String?, cartId: Int?) = safeApiCall {
        homeEndPoint.getProducts(lat, lng, cartId)
    }

    override suspend fun getProductDetails(id: String) = safeApiCall {
        homeEndPoint.getProductDetails(id)
    }

    override suspend fun notifyMe(productId: String) = safeApiCall {
        homeEndPoint.notifyMe(productId)
    }

    override suspend fun getDefaultAddress() = safeApiCall {
        homeEndPoint.getDefaultAddress()
    }

    override suspend fun addToCart(
        cityId: Int,
        userId: Int,
        productId: Int,
        amount: String,
        cartId: Int?,
        latitude: String,
        longitude: String,
        mathType: String
    ) = safeApiCall {
        homeEndPoint.addToCart(
            cityId,
            userId,
            productId,
            amount,
            cartId,
            latitude,
            longitude,
            mathType
        )
    }

    override suspend fun getCartId(userId: Int?) = safeApiCall {
        homeEndPoint.getCartId(userId)
    }

    override suspend fun getMinAmount() = safeApiCall {
        homeEndPoint.getMinAmount()
    }

    override suspend fun getReceiptDetails(
        cartId: Int,
        promoCode: String?,
        payWithBalance: Boolean?
    ) = safeApiCall {
        homeEndPoint.getReceiptDetails(cartId, promoCode, payWithBalance)
    }

    override suspend fun getNewReceiptDetails(
        cartId: Int,
        promoCode: String?,
        payWithBalance: Boolean?
    ) = safeApiCall {
        homeEndPoint.getNewReceiptDetails(cartId, promoCode, payWithBalance)
    }

    override suspend fun getAvailableShifts(cityId: Int, deliveryDate: String) = safeApiCall {
        homeEndPoint.getAvailableShifts(cityId, deliveryDate)

    }

    override suspend fun getPaymentMethods() = safeApiCall {
        homeEndPoint.getPaymentMethods()
    }

    override suspend fun getCartItems(cardId: Int) = safeApiCall {
        homeEndPoint.getCartItems(cardId)
    }

    override suspend fun getNewCartItems(cardId: Int) = safeApiCall {
        homeEndPoint.getNewCartItems(cardId)
    }

    override suspend fun createOrder(orderRequest: OrderRequest, cityId: Int) = safeApiCall {
        homeEndPoint.createOrder(orderRequest, cityId)
    }

}
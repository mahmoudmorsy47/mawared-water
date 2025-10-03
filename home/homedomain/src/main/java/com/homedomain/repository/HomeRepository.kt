package com.homedomain.repository

import com.coredomain.entity.BaseResponse
import com.coredomain.util.DataState
import com.homedomain.model.AddToCartModel
import com.homedomain.model.AvailableShiftsModel
import com.homedomain.model.CartIdModel
import com.homedomain.model.CartPriceModel
import com.homedomain.model.CartProductsModel
import com.homedomain.model.CreateOrderModel
import com.homedomain.model.DefaultAddressModel
import com.homedomain.model.MinAmountModel
import com.homedomain.model.OrderRequest
import com.homedomain.model.PaymentMethodsModel
import com.homedomain.model.ProductsModel
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    suspend fun getProducts(
        lat: String?,
        lng: String?,
        cartId: Int?
    ): Flow<DataState<ProductsModel>>

    suspend fun getProductDetails(id: String): Flow<DataState<BaseResponse<ProductsModel>>>
    suspend fun notifyMe(productId: String): Flow<DataState<BaseResponse<Unit>>>
    suspend fun getDefaultAddress(): Flow<DataState<DefaultAddressModel>>
    suspend fun addToCart(
        cityId: Int,
        userId: Int,
        productId: Int,
        amount: String,
        cartId: Int?,
        latitude: String,
        longitude: String,
        mathType: String
    ): Flow<DataState<AddToCartModel>>

    suspend fun getCartId(userId: Int?): Flow<DataState<CartIdModel>>
    suspend fun getMinAmount(): Flow<DataState<MinAmountModel>>
    suspend fun getReceiptDetails(
        cartId: Int,
        promoCode: String?,
        payWithBalance: Boolean?
    ): Flow<DataState<CartPriceModel>>

    suspend fun getNewReceiptDetails(
        cartId: Int,
        promoCode: String?,
        payWithBalance: Boolean?
    ): Flow<DataState<CartPriceModel>>

    suspend fun getAvailableShifts(
        cityId: Int,
        deliveryDate: String
    ): Flow<DataState<AvailableShiftsModel>>

    suspend fun getPaymentMethods(): Flow<DataState<PaymentMethodsModel>>
    suspend fun getCartItems(cardId: Int): Flow<DataState<CartProductsModel>>
    suspend fun getNewCartItems(cardId: Int): Flow<DataState<CartProductsModel>>
    suspend fun createOrder(
        orderRequest: OrderRequest,
        cityId: Int
    ): Flow<DataState<CreateOrderModel>>
}
package com.homedata.remote

import com.coredomain.entity.BaseResponse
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
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface HomeEndPoint {
    @GET("products")
    suspend fun getProducts(
        @Query("lat") lat: String?,
        @Query("long") lng: String?,
        @Query("cart_id") cartId: Int?
    ): ProductsModel

    @GET("products/{id}/show")
    suspend fun getProductDetails(@Path("id") id: String): BaseResponse<ProductsModel>

    @POST("products/{product}/notify-me-if-available")
    suspend fun notifyMe(@Path("product") productId: String): BaseResponse<Unit>

    @GET("addresses/get-default-address")
    suspend fun getDefaultAddress(): DefaultAddressModel

    @POST("carts/add")
    suspend fun addToCart(
        @Header("city_id") cityId: Int,
        @Query("user_id") userId: Int,
        @Query("product_id") productId: Int,
        @Query("amount") amount: String,
        @Query("cart_id") cartId: Int?,
        @Query("lat") latitude: String,
        @Query("lng") longitude: String,
        @Query("math_type") mathType: String,
    ): AddToCartModel

    @GET("carts/{userId}/user-cart")
    suspend fun getCartId(@Path("userId") userId: Int?): CartIdModel

    @GET("settings/orders/min-amount")
    suspend fun getMinAmount(): MinAmountModel

    @FormUrlEncoded
    @POST("orders/receipt-details")
    suspend fun getReceiptDetails(
        @Field("cart_id") cartId: Int,
        @Field("promo_code") promoCode: String?,
        @Field("pay_with_balance") payWithBalance: Boolean?
    ): CartPriceModel

    @FormUrlEncoded
    @POST("orders/receipt-details2")
    suspend fun getNewReceiptDetails(
        @Field("cart_id") cartId: Int,
        @Field("promo_code") promoCode: String?,
        @Field("pay_with_balance") payWithBalance: Boolean?
    ): CartPriceModel

    @FormUrlEncoded
    @POST("orders/get-available-shifts")
    suspend fun getAvailableShifts(
        @Header("city_id") cityId: Int,
        @Field("delivery_date") deliveryDate: String
    ): AvailableShiftsModel

    @GET("settings/payment-methods")
    suspend fun getPaymentMethods(): PaymentMethodsModel

    @GET("carts/{card_id}/items")
    suspend fun getCartItems(@Path("card_id") cardId: Int): CartProductsModel

    @GET("carts/{card_id}/cartitems")
    suspend fun getNewCartItems(@Path("card_id") cardId: Int): CartProductsModel

    @POST("orders/create")
    suspend fun createOrder(
        @Body orderRequest: OrderRequest, @Header("city_id") cityId: Int,
    ): CreateOrderModel

    @GET("settings/slider")
    suspend fun getSlider(): BaseResponse<List<String>>

}

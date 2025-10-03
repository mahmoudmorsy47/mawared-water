package com.homeui.main

import android.annotation.SuppressLint
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.PagerSnapHelper
import com.aait.commonui.util.setPriceWithCurrencyIcon
import com.aait.coreui.base.BaseFragment
import com.aait.homeui.R
import com.aait.homeui.databinding.FragmentHomeBinding
import com.coredomain.util.DataState
import com.homeui.main.adapter.BannerAdapter
import com.homeui.main.adapter.ProductsAdapter
import dagger.hilt.android.AndroidEntryPoint
import gun0912.tedimagepicker.util.ToastUtil.showToast
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {

    private val viewModel by viewModels<HomeViewModel>()
    private val bannerAdapter by lazy { BannerAdapter() }


    private val productsAdapter by lazy {
        ProductsAdapter(onAddProductClick = { productId ->
            viewModel.addToCart(productId, "1", "plus")
        }, onAddClick = { productId ->
            viewModel.addToCart(productId, "1", "plus")
        }, onMunsClick = { productId ->
            viewModel.addToCart(productId, "1", "minus")
        })
    }

    override fun handleClicks() {
        binding.cvCart.setOnClickListener {
            mNavigation.navigate(
                R.id.action_containerFragment_to_cartFragment,
                bundleOf("cartId" to viewModel.cartId)
            )
        }
    }

    override fun onViewCreated() {
        initRV()
    }

    override fun onResume() {
        super.onResume()
        viewModel.getDefaultAddress()
        lifecycleScope.launch {
            getUserData { userData ->
                viewModel.userId = userData?.user?.id
                viewModel.getIdOfCart()
            }
        }
    }

    private fun initRV() {
        with(binding) {
            rvProducts.adapter = productsAdapter
            rvBanner.adapter = bannerAdapter
            val pagerSnapHelper = PagerSnapHelper()
            pagerSnapHelper.attachToRecyclerView(rvBanner)
            viewLifecycleOwner.lifecycleScope.launch {
                var current = 0
                while (true) {
                    delay(2000L)
                    current = (current + 1) % 2
                    rvBanner.smoothScrollToPosition(current)
                }
            }
            bannerAdapter.submitList(
                listOf(
                    "https://fastly.picsum.photos/id/225/200/300.jpg?hmac=HoopVmaDuZW8v_8n33eWQvN3hdmFj9gP2m3AWvybT8s",
                    "https://fastly.picsum.photos/id/301/200/300.jpg?hmac=J1lB0L-QDteqCpkHkYdHQBz6JYeppA2L1Y_8LRGLVfY"
                )
            )
        }
    }

    override fun startObserver() {
        minAmountObserver()
        getCartIdObserver()
        addToCartObserver()
        getProductsObserver()
        getDefaultAddressObserver()
    }

    private fun minAmountObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.minAmountResponse.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest { response ->
                    when (response) {
                        is DataState.Error -> {}
                        is DataState.Idle -> {}
                        is DataState.Loading -> {}
                        is DataState.Success -> {
                            response.data.data.let { minAmount ->
                                binding.tvMinimumOrder.text = getString(
                                    R.string.minimum_order_must_be_cartoons,
                                    minAmount?.amount.toString()
                                )
                            }
                        }
                    }
                }
        }
    }

    private fun getCartIdObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.cartIdResponse.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest { response ->
                    when (response) {
                        is DataState.Error -> {
                        }

                        is DataState.Idle -> {
                        }

                        is DataState.Loading -> {
                        }

                        is DataState.Success -> {
                            response.data.let { cartData ->
                                viewModel.cartId = cartData.data?.cartId
                                viewModel.getProducts()
                            }
                        }
                    }
                }
        }
    }

    @SuppressLint("SetTextI18n", "DefaultLocale")
    private fun getProductsObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.productsResponse.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest { response ->
                    when (response) {
                        is DataState.Error -> {}
                        is DataState.Idle -> {}
                        is DataState.Loading -> {}
                        is DataState.Success -> {
                            viewModel.totalCount = 0
                            viewModel.totalPrice = 0.0
                            response.data.let { products ->
                                products.products?.let { productsAdapter.submitList(it) }
                                products.products?.forEach {
                                    viewModel.totalCount += it.inCartQuantity!!
                                    viewModel.totalPrice += it.inCartQuantity!!.toDouble() * it.finalPrice!!
                                    binding.cvCart.isVisible = viewModel.totalCount != 0
                                    binding.tvTotalCount.text = viewModel.totalCount.toString()
                                    binding.tvTotalPrice.setPriceWithCurrencyIcon(viewModel.totalPrice)
                                }


                            }
                        }
                    }
                }
        }
    }

    private fun getDefaultAddressObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.addressResponse.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest { response ->
                    when (response) {
                        is DataState.Error -> {
                            progressUtil.hideProgress()
                            response.throwable.message?.let { it1 -> showToast(it1) }

                        }

                        is DataState.Idle -> {
                            progressUtil.hideProgress()
                        }

                        is DataState.Loading -> {
                        }

                        is DataState.Success -> {
                            progressUtil.hideProgress()
                            response.data.data?.let { addresses ->
                                if (addresses.lat.isNullOrEmpty()) {
                                    productsAdapter.haveAddress = false
                                    binding.tvLocation.text =
                                        getString(R.string.select_your_location_please)
                                } else {
                                    productsAdapter.haveAddress = true
                                    binding.tvLocation.text = addresses.address
                                    viewModel.lat = addresses.lat
                                    viewModel.lng = addresses.lng
                                    viewModel.cityId = addresses.cityId ?: 0
                                }

                            }
                        }
                    }
                }
        }
    }

    private fun addToCartObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.addToCartResponse.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest { response ->
                    when (response) {
                        is DataState.Error -> {}
                        is DataState.Idle -> {}
                        is DataState.Loading -> {}
                        is DataState.Success -> {
                            viewModel.getIdOfCart()
                        }
                    }
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        progressUtil.hideProgress()
    }


}
package com.aait.authui.register

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.aait.authdomain.model.CitiesModel
import com.aait.authui.R
import com.aait.authui.databinding.FragmentRegisterBinding
import com.aait.commondomain.exceptions.ValidationException
import com.aait.commonui.util.openSelectionBottomSheet
import com.aait.coreui.base.BaseFragment
import com.aait.coreui.util.fetchText
import com.aait.coreui.util.openMainActivity
import com.aait.coreui.util.showToast
import com.coredomain.util.DataState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {

    private val viewModel by viewModels<RegisterViewModel>()

    override fun onViewCreated() {
        registerObserver()
        getCitiesObserver()
    }

    override fun handleClicks() {
        with(binding) {
            btnConfirm.setOnClickListener {
                if (binding.etName.fetchText().isEmpty()) requireActivity().showToast(
                    getString(
                        R.string.please_enter_your_name
                    )
                )
                else viewModel.register(
                    binding.etName.fetchText(),
                    binding.etEmail.fetchText()
                )
            }

            etCity.setOnClickListener {
                setCitiesBottomSheet(viewModel.cities)
            }

        }
    }

    private fun setCitiesBottomSheet(cities: List<CitiesModel.Data>) {
        openSelectionBottomSheet(cities, { it.name }) { selectedIndex ->
            viewModel.cityId = cities[selectedIndex].id!!
            binding.etCity.setText(cities[selectedIndex].name)
        }
    }

    private fun getCitiesObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.citiesResponse.flowWithLifecycle(lifecycle, Lifecycle.State.CREATED)
                .collectLatest {
                    when (it) {
                        is DataState.Error -> {

                        }

                        is DataState.Idle -> {
                            progressUtil.hideProgress()
                        }

                        is DataState.Loading -> {
                            progressUtil.showProgress()
                        }

                        is DataState.Success -> {
                            progressUtil.hideProgress()
                            it.data.data?.let { cities ->
                                viewModel.cities = cities
                                binding.etCity.setText(cities[0].name)
                                viewModel.cityId = cities[0].id!!
                            }
                        }

                    }
                }
        }
    }

    private fun registerObserver() {
        lifecycleScope.launch {
            viewModel.registerResponse.collectLatest { response ->
                when (response) {
                    is DataState.Error -> {
                        when (response.throwable) {
                            is ValidationException.InValidVerificationCodeException -> {
                                requireActivity().showToast(getString(R.string.the_validation_code_must_be_4_numbers))
                            }

                            else -> {
                                progressUtil.hideProgress()
                                requireActivity().showToast(getString(R.string.the_verification_code_is_incorrect))
                            }
                        }

                    }

                    is DataState.Idle -> {
                        progressUtil.hideProgress()
                    }

                    is DataState.Loading -> {
                        progressUtil.showProgress()
                    }

                    is DataState.Success -> {
                        progressUtil.hideProgress()
                        response.data.data.let { authData ->
                            lifecycleScope.launch {
                                viewModel.saveUserData(authData?.name, authData?.email)
                                requireActivity().openMainActivity()
                            }
                        }
                    }
                }
            }
        }
    }
}
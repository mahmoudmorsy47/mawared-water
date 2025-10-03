package com.aait.authui.login

import androidx.core.os.bundleOf
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.aait.authui.R
import com.aait.authui.databinding.FragmentLoginBinding
import com.aait.commondomain.exceptions.ValidationException
import com.aait.coreui.base.BaseFragment
import com.aait.coreui.util.fetchText
import com.coredomain.util.DataState
import dagger.hilt.android.AndroidEntryPoint
import gun0912.tedimagepicker.util.ToastUtil.showToast
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {

    private val viewModel by viewModels<LoginViewModel>()

    override fun onViewCreated() {
        loginObserver()
    }

    override fun handleClicks() {
        with(binding) {
            btnLogin.setOnClickListener { viewModel.login(binding.layoutPhone.etPhone.fetchText()) }
            tvPolicyPrivacy.setOnClickListener {
                findNavController().navigate(R.id.action_loginFragment_to_privacyFragment)
            }
        }
    }


    private fun loginObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.loginResponse.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest { response ->
                    when (response) {
                        is DataState.Error -> {
                            progressUtil.hideProgress()
                            when (response.throwable) {
                                is ValidationException.InValidPhoneException -> {
                                    binding.layoutPhone.layoutPhoneMail.setErrorMsg(R.string.error_invalid_phone)
                                }

                                else -> {
                                    showToast(getString(R.string.something_went_wrong))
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
                            response.data.data?.otpCode.let {
                                findNavController().navigate(
                                    R.id.action_loginFragment_to_activationFragment,
                                    bundleOf("phone" to binding.layoutPhone.etPhone.fetchText())
                                )
                            }
                        }
                    }
                }
        }
    }
}
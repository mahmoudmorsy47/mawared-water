package com.aait.authui.activation

import android.annotation.SuppressLint
import android.os.CountDownTimer
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.aait.authui.R
import com.aait.authui.databinding.FragmentVerificationBinding
import com.aait.commondomain.exceptions.ValidationException
import com.aait.coreui.base.BaseFragment
import com.aait.coreui.util.fetchText
import com.aait.coreui.util.openMainActivity
import com.aait.coreui.util.showToast
import com.coredomain.util.DataState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ActivationFragment :
    BaseFragment<FragmentVerificationBinding>(FragmentVerificationBinding::inflate) {

    private val viewModel by viewModels<ActivationViewModel>()

    private lateinit var timer: CountDownTimer

    override fun onViewCreated() {
        getFirebaseToken { deviceId ->
            viewModel.deviceId = deviceId
        }
        startTimer()
    }

    private fun startTimer() {
        binding.tvSendCodeAgain.isEnabled = false
        timer = object : CountDownTimer(60000, 1000) {
            @SuppressLint("SetTextI18n")
            override fun onTick(millisUntilFinished: Long) {
                try {
                    binding.tvTimer.text = "00:${millisUntilFinished / 1000}"
                } catch (_: Exception) {
                }
            }

            @SuppressLint("SetTextI18n")
            override fun onFinish() {
                try {
                    binding.tvSendCodeAgain.isEnabled = true
                    binding.tvTimer.text = "00:00"
                } catch (_: Exception) {
                }
            }
        }
        timer.start()
    }

    override fun handleClicks() {
        binding.btnEnter.setOnClickListener {
            viewModel.activate(
                arguments?.getString("phone")!!,
                binding.pvPinCode.fetchText(),
            )

        }
        binding.tvSendCodeAgain.setOnClickListener {
            startTimer()
//            viewModel.resendCode(args.phone, args.countryCode)
        }
    }

    override fun startObserver() {
//        resendCodeObserver()
        activateObserver()
    }

//    private fun resendCodeObserver() {
//        lifecycleScope.launch {
//            viewModel.resendCodeResponse.collectLatest {
//                it.applyCommonSideEffects(this@ActivationFragment, showSuccessToast = true) {
//                    startTimer()
//                }
//            }
//        }
//    }

    private fun activateObserver() {
        lifecycleScope.launch {
            viewModel.activateResponse.collectLatest { response ->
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
                                viewModel.saveToken(authData?.accessToken)
                                viewModel.saveUserData(authData)
                                if (authData?.newUser == true) {
                                    findNavController().navigate(R.id.action_to_registerFragment)
                                } else {
                                    requireActivity().openMainActivity()
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        timer.cancel()
        super.onDestroyView()
    }
}
package com.aait.splashui.splash

import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.aait.coreui.base.BaseFragment
import com.aait.coreui.util.openAuthActivity
import com.aait.coreui.util.openMainActivity
import com.aait.splashui.R
import com.aait.splashui.databinding.FragmentSplashBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    private val viewModel by viewModels<SplashViewModel>()

    override fun onViewCreated() {
        onOpenSplash()
    }

    private fun onOpenSplash() {
        setAnimation()
    }

    private fun setAnimation() {
        lifecycleScope.launch {
            val fromDown = AnimationUtils.loadAnimation(requireContext(), R.anim.from_down)
            binding.ivLogo.startAnimation(fromDown)

            fromDown.setAnimationListener(object : Animation.AnimationListener {
                override fun onAnimationStart(p0: Animation?) {
                }

                override fun onAnimationEnd(p0: Animation?) {
                    lifecycleScope.launch {
                        delay(1000)
                        getUserData { userData ->
                            if (userData?.user == null) requireActivity().openAuthActivity()
                            else requireActivity().openMainActivity()
                        }
                    }
                }

                override fun onAnimationRepeat(p0: Animation?) {}
            })
        }
    }
}
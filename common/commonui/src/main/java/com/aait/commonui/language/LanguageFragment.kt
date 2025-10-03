package com.aait.commonui.language

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.aait.commonui.R
import com.aait.coreui.base.BaseFragment
import com.aait.coreui.util.Constants
import com.aait.commonui.databinding.FragmentLanguageBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LanguageFragment : BaseFragment<FragmentLanguageBinding>(FragmentLanguageBinding::inflate) {

    private val viewModel by viewModels<LanguageViewModel>()

    private val args: LanguageFragmentArgs by navArgs()

    override fun onViewCreated() {
        viewModel.getLanguage()
    }

    override fun handleClicks() {
        with(binding) {
            btnAr.setOnClickListener { changeLanguage(Constants.ARABIC) }
            btnEn.setOnClickListener { changeLanguage(Constants.ENGLISH) }
            btnConfirm.setOnClickListener {
                if (args.from == "splash") {
                    lifecycleScope.launch {
                        viewModel.setIsFirstTime(false)
                        findNavController().navigate(R.id.action_global_introFragment)
                    }
                } else {
                    findNavController().popBackStack()
                }
            }
        }
    }

    private fun changeLanguage(lang: String) {
        lifecycleScope.launch {
            viewModel.setLanguage(lang)
            val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(lang)
            AppCompatDelegate.setApplicationLocales(appLocale)
        }
    }

    private fun langObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.langObserver.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest {
                    with(binding) {
                        btnAr.isActivated = it == Constants.ARABIC
                        btnEn.isActivated = it == Constants.ENGLISH
                    }
                }
        }
    }

    override fun startObserver() {
        super.startObserver()

        langObserver()
    }
}
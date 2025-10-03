package com.aait.commonui.container

import androidx.navigation.Navigation
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupWithNavController
import com.aait.commonui.databinding.FragmentContainerBinding
import com.aait.coreui.base.BaseFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ContainerFragment :
    BaseFragment<FragmentContainerBinding>(FragmentContainerBinding::inflate) {

    override fun onViewCreated() {}

    override fun onResume() {
        super.onResume()

        setupBottomNavigationView()
    }

    override fun handleClicks() {}

    private fun setupBottomNavigationView() {
        val navController = Navigation.findNavController(requireActivity(), binding.container.id)
        NavigationUI.setupWithNavController(binding.bnv, navController)
        binding.bnv.setupWithNavController(navController)
    }
}
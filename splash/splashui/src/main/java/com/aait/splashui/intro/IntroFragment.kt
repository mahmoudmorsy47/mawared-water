package com.aait.splashui.intro

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.aait.coreui.base.BaseFragment
import com.aait.coreui.base.util.applyCommonSideEffects
import com.aait.coreui.util.openAuthActivity
import com.aait.coreui.util.toGone
import com.aait.coreui.util.toVisible
import com.aait.splashui.databinding.FragmentIntroBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class IntroFragment : BaseFragment<FragmentIntroBinding>(FragmentIntroBinding::inflate) {

    private val viewModel by viewModels<IntroViewModel>()

    private val adapter by lazy { IntroAdapter() }

    override fun onViewCreated() {
        initRV()
    }

    override fun handleClicks() {
        binding.btnNext.setOnClickListener {
            handleNextBtn()
            handleButtonsViews()
        }
        binding.btnStart.setOnClickListener {
            binding.btnSkip.performClick()
        }
        binding.btnSkip.setOnClickListener {
            openAuth()
        }
    }

    private fun initRV() {
        binding.rvIntro.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = adapter
            setHasFixedSize(true)
            itemAnimator = DefaultItemAnimator()
        }.also {
            val pagerSnapHelper = PagerSnapHelper()
            pagerSnapHelper.attachToRecyclerView(it)
            binding.introIndicator.attachToRecyclerView(it, pagerSnapHelper)
            adapter.registerAdapterDataObserver(binding.introIndicator.adapterDataObserver)
        }.addOnScrollListener(scrollListener)
    }

    private val scrollListener = object : RecyclerView.OnScrollListener() {
        override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
            super.onScrolled(recyclerView, dx, dy)
            viewModel.currentPosition =
                (recyclerView.layoutManager as LinearLayoutManager).findFirstVisibleItemPosition()
            handleButtonsViews()
        }
    }

    private fun handleNextBtn() {
        if (viewModel.currentPosition == adapter.currentList.lastIndex) {
            openAuth()
        } else {
            scrollToNextPosition()
        }
    }

    private fun handleButtonsViews() {

        if (viewModel.currentPosition == (adapter.currentList.lastIndex)) {
            binding.btnStart.toVisible()
            binding.btnNext.toGone()
        } else {
            binding.btnStart.toGone()
            binding.btnNext.toVisible()
        }
    }

    private fun openAuth() {
        requireActivity().openAuthActivity()
    }

    private fun scrollToNextPosition() {
        viewModel.currentPosition += 1
        binding.rvIntro.smoothScrollToPosition(viewModel.currentPosition)
    }

    private fun getIntroListener() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.introResponse.flowWithLifecycle(lifecycle, Lifecycle.State.STARTED)
                .collectLatest { it ->
                    it.applyCommonSideEffects(this@IntroFragment) {
                        adapter.submitList(it.data?.intros)
                    }
                }
        }
    }

    override fun startObserver() {
        super.startObserver()

        getIntroListener()
    }
}
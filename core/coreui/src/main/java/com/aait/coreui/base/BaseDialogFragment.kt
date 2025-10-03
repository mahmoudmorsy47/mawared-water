package com.aait.coreui.base

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import androidx.viewbinding.ViewBinding
import com.aait.coreui.R
import com.aait.coreui.base.util.NetworkExtensionsActions
import com.aait.coreui.util.ProgressUtil
import com.aait.coreui.util.ToastType
import com.aait.coreui.util.createDialog
import com.aait.coreui.util.openAuthActivity
import com.aait.coreui.util.showToast
import com.coredomain.entity.BaseResponse
import com.coredomain.repo.PreferenceRepository
import com.coredomain.util.DataState
import com.coredomain.util.ResponseStatusConstants
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

abstract class BaseDialogFragment<VB : ViewBinding>(private val inflate: Inflate<VB>) :
    DialogFragment(), NetworkExtensionsActions {

    @Inject
    lateinit var progressUtil: ProgressUtil

    @Inject
    lateinit var preferenceRepository: PreferenceRepository


    private var _binding: VB? = null
    val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NO_TITLE, R.style.DialogStyle)
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        if (_binding == null) {
            _binding = inflate.invoke(inflater, container, false)
        }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startObserver()
        handleClicks()
        onViewCreated()
    }

    open fun startObserver() {

    }

    open fun handleClicks() {}

    abstract fun onViewCreated()

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }


    protected fun onLogout() {
        lifecycleScope.launch {
            preferenceRepository.onLogout()
        }

        requireActivity().openAuthActivity()
    }

    override fun onLoad(showLoading: Boolean) {
        if (showLoading)
            progressUtil.showProgress()
        else
            progressUtil.hideProgress()
    }

    override fun onCommonError(exceptionMsgId: Int) {
        onLoad(false)
        Toast.makeText(requireContext(), getString(exceptionMsgId), Toast.LENGTH_SHORT).show()
        onFailAll()
    }

    override fun onShowSuccessToast(msg: String?) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
    }

    override fun onFail(msg: String?) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
        onFailAll()
    }

    open fun onFailAll() {

    }

    override fun authorizationNeedActive(msg: String) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
    }

    override fun authorizationFail() {
        requireActivity().createDialog(
            getString(R.string.text_alert),
            getString(R.string.un_auth),
            getString(R.string.text_ok),
            {
                onLogout()
            })
    }

    override fun block() {
        requireActivity().createDialog(
            getString(R.string.text_alert),
            getString(R.string.block),
            getString(R.string.text_ok),
            {
                onLogout()
            })
    }
}
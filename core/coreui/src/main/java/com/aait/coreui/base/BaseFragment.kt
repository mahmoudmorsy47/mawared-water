package com.aait.coreui.base

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.os.bundleOf
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.setFragmentResultListener
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.viewbinding.ViewBinding
import com.aait.coreui.R
import com.aait.coreui.base.util.NetworkExtensionsActions
import com.aait.coreui.databinding.ToolbarMainBinding
import com.aait.coreui.util.ProgressUtil
import com.aait.coreui.util.ToastType
import com.aait.coreui.util.createDialog
import com.aait.coreui.util.fromJson
import com.aait.coreui.util.hideKeyboard
import com.aait.coreui.util.openAuthActivity
import com.aait.coreui.util.showToast
import com.coredomain.entity.UserData
import com.coredomain.repo.PreferenceRepository
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

typealias Inflate<T> = (LayoutInflater, ViewGroup?, Boolean) -> T

abstract class BaseFragment<VB : ViewBinding>(private val inflate: Inflate<VB>) : Fragment(),
    NetworkExtensionsActions {

    @Inject
    lateinit var progressUtil: ProgressUtil

    @Inject
    lateinit var preferenceRepository: PreferenceRepository

    val mNavigation by lazy {
        requireActivity().findNavController(R.id.nav_host_fragment)
    }

    private var refreshFragment: Boolean = false

    private var _binding: VB? = null
    val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = inflate.invoke(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        startObserver()
        receiveData()
        handleClicks()
        onViewCreated()
    }

    fun TextInputLayout.setErrorMsg(@StringRes errorMsg: Int) {
        error = getString(errorMsg)
        editText?.addTextChangedListener {
            error = null
            isErrorEnabled = false
        }
    }

    open fun startObserver() {}

    abstract fun onViewCreated()

    open fun handleClicks() {}

    open fun receiveData() {}

    protected fun initToolbar(toolbar: Toolbar, title: String) {
        view?.hideKeyboard()
        (activity as AppCompatActivity).setSupportActionBar(toolbar)
        (activity as AppCompatActivity).supportActionBar?.title = title
        (activity as AppCompatActivity).supportActionBar?.setDisplayShowTitleEnabled(true)
        (activity as AppCompatActivity).supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationIcon(R.drawable.ic_back)
    }

    fun updatePreviousFragment() {
        setFragmentResult("update", bundleOf("update" to true))
    }

    fun updatePreviousFragmentListener(callBack: (Boolean) -> Unit) {
        setFragmentResultListener("update") { _, bundle ->
            val b = bundle.getBoolean("update")
            callBack.invoke(b)
        }
    }

    fun getFirebaseToken(action: (String) -> Unit) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                val token = preferenceRepository.getFirebaseToken().first()
                if (token.isEmpty()) getFirebaseTokenFromServer(action)
                else action.invoke(token)
            }
        }
    }

    private fun getFirebaseTokenFromServer(action: (String) -> Unit) {
        onLoad(true)
        FirebaseMessaging.getInstance().token.addOnCompleteListener {
            if (it.isSuccessful) {
                lifecycleScope.launch { preferenceRepository.setFirebaseToken(it.result) }
                action(it.result)
            } else {
                activity?.showToast(getString(R.string.no_internet_connection))
            }
            onLoad(false)
        }
    }

    protected suspend fun onLogout() {
        lifecycleScope.async { preferenceRepository.onLogout() }.await()
        requireActivity().openAuthActivity()
    }

    fun ToolbarMainBinding.init(title: String) {
        this.tvToolbarTitle.text = title
        this.ivBack.setOnClickListener { findNavController().popBackStack() }
        this.tvToolbarTitle.setOnClickListener { ivBack.performClick() }
    }

    open fun checkIfAuth(callBack: (Boolean) -> Unit) {
        lifecycleScope.launch {
            val user = preferenceRepository.getUserData().first()
            if (user.isNotEmpty()) callBack.invoke(true)
            else openLoginDialog()
        }
    }

    override fun onLoad(showLoading: Boolean) {
        if (showLoading) progressUtil.showProgress()
        else progressUtil.hideProgress()
    }

    override fun onCommonError(exceptionMsgId: Int) {
        onLoad(false)
        requireActivity().showToast(getString(exceptionMsgId), ToastType.ERROR)
        onFailAll()
    }

    override fun onShowSuccessToast(msg: String?) {
        requireActivity().showToast(msg, ToastType.SUCCESS)
    }

    override fun onFail(msg: String?) {
        requireActivity().showToast(msg, ToastType.ERROR)
        onFailAll()
    }

    open fun onFailAll() {}

    override fun authorizationNeedActive(msg: String) {
        requireActivity().showToast(msg, ToastType.WARNING)
    }

    override fun authorizationFail() {
        requireActivity().createDialog(
            getString(R.string.text_alert),
            getString(R.string.un_auth),
            getString(R.string.text_ok),
            {
                lifecycleScope.launch(Dispatchers.IO) {
                    onLogout()
                }
            })
    }

    override fun block() {
        requireActivity().createDialog(
            getString(R.string.text_alert),
            getString(R.string.block),
            getString(R.string.text_ok),
            {
                lifecycleScope.launch(Dispatchers.IO) {
                    onLogout()
                }
            })
    }

    open suspend fun getUserData(authData: (UserData.Data?) -> Unit) {
        var userData: UserData.Data? = null
        lifecycleScope.async {
            userData =
                preferenceRepository.getUserData().first().takeIf { it.isNotEmpty() }?.fromJson()
        }.await()
        authData.invoke(userData)
    }

    private fun openLoginDialog() {
        val dialog = AlertDialog.Builder(context).create()
        dialog?.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog?.setCancelable(false)

        if (dialog?.window != null) dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        )

        dialog.setButton(AlertDialog.BUTTON_POSITIVE, getString(R.string.yes)) { _, _ ->
            dialog.dismiss()
            requireActivity().openAuthActivity()
        }

        dialog.setButton(AlertDialog.BUTTON_NEGATIVE, getString(R.string.no)) { _, _ ->
            dialog.dismiss()
        }

        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()

        requireView().hideKeyboard()
        _binding = null
    }
}
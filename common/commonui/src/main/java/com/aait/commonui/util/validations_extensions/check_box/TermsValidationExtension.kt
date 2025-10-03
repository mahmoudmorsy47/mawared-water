package com.aait.commonui.util.validations_extensions.check_box

import android.widget.CheckBox
import android.widget.TextView
import com.aait.commondomain.exceptions.ValidationException
import com.aait.commonui.R
import com.google.android.material.textfield.TextInputLayout


fun CheckBox.validate(vararg errors: ValidationException?) {

    for (i in errors)
        when (i) {


            is ValidationException.InValidCheckedCorrectDataException -> {
                this.error =
                    this.context.getString(R.string.should_accept_this)
                break
            }

            else -> this.error = null
        }
}
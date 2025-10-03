package com.aait.commonui.util.validations_extensions.text

import android.widget.TextView
import com.aait.commondomain.exceptions.ValidationException
import com.aait.commonui.R
import com.aait.commonui.util.validations_extensions.check_box.validate


fun TextView.validate(vararg errors: ValidationException?) {

    for (i in errors)
        when (i) {

            is ValidationException.InValidDeliveryTypeException -> {
                this.error = ""
                break
            }

            is ValidationException.InValidDeliveryServiceException -> {
                this.error = this.context.getString(R.string.select_delivery_at_least)
                break
            }


            is ValidationException.InValidTermsException -> {
                this.error = this.context.getString(R.string.should_accept_this)
                break
            }


            is ValidationException.InValidProductOptionsException -> {
                this.text = this.context.getString(R.string.select_all_this_features_first)
                this.error = this.context.getString(R.string.select_all_this_features_first)
                break
            }

            is ValidationException.InValidImgException -> {
//                this.text = this.context.getString(R.string.please_select_img)
//                this.error = this.context.getString(R.string.please_select_img)
                break
            }

            else -> {
                this.text = ""
                this.error = null
            }

        }

}

package com.aait.commonui.util.validations_extensions.spinners

import android.widget.Spinner
import android.widget.TextView
import androidx.core.view.size
import com.aait.commondomain.exceptions.ValidationException
import com.aait.commonui.R


fun Spinner.validate(vararg errors: ValidationException?) {

    if (this.size > 0)
        for (i in errors) {
            when (i) {

                is ValidationException.InValidCategoryException -> {
                    val textView: TextView = this.selectedView as TextView
//                    textView.error = this.context.getString(R.string.select_country)

                }


                is ValidationException.InValidCountriesIdsException -> {
                    val textView: TextView = this.selectedView as TextView
//                    textView.error = this.context.getString(R.string.select_country)

                }

                is ValidationException.InValidCityException -> {
                    val textView: TextView = this.selectedView as TextView
//                        textView.error = this.context.getString(R.string.select_city)
                }

                is ValidationException.InValidCitiesIdsException -> {
                    val textView: TextView = this.selectedView as TextView
//                        textView.error = this.context.getString(R.string.select_city)
                }

                ValidationException.InValidCountryIdException -> {
                    if (this.size > 0) {
                        val textView: TextView = this.selectedView as TextView
//                        textView.error = this.context.getString(R.string.select_country)
                    }
                }

                is ValidationException.InValidDeliveryCityPriceIdException -> {
                    if (this.size > 0) {
                        val textView: TextView = this.selectedView as TextView
//                        textView.error = this.context.getString(R.string.select_city)
                    }
                }

                else -> {
                    (this.selectedView as TextView).error = null
                }

            }

        }

}
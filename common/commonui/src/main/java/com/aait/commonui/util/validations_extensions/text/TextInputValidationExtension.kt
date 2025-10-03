package com.aait.commonui.util.validations_extensions.text

import com.aait.commondomain.exceptions.ValidationException
import com.aait.commonui.R
import com.google.android.material.textfield.TextInputLayout


fun TextInputLayout.validate(vararg errors: ValidationException?) {

    for (i in errors)
        when (i) {


            is ValidationException.InValidEmptyNotesException -> {
                this.error =
                    this.context.getString(R.string.enter_desc)
                break
            }


            is ValidationException.InValidDateException -> {
                this.error =
                    this.context.getString(R.string.enter_date)
                break
            }


            is ValidationException.InValidTimeException -> {
                this.error =
                    this.context.getString(R.string.enter_time)
                break
            }

            is ValidationException.InValidSingleBidValueException -> {
                this.error =
                    this.context.getString(R.string.enter_single_bid_value)
                break
            }

            is ValidationException.InValidStartBiddingNuException -> {
                this.error =
                    this.context.getString(R.string.enter_start_bidding_value)
                break
            }

            is ValidationException.InValidBoxesNuException -> {
                this.error =
                    this.context.getString(R.string.enter_boxes_nu)
                break
            }

            is ValidationException.InValidCountriesIdsException -> {
                this.error =
//                    this.context.getString(R.string.select_country)
                    break
            }

            is ValidationException.InValidCitiesIdsException -> {
//                this.error = this.context.getString(R.string.select_city)
                break
            }


            is ValidationException.InValidReturnOrderReasonException -> {
                this.error =
                    this.context.getString(R.string.enter_return_reason)
                break
            }


            is ValidationException.InValidSellingPriceException -> {
                this.error =
                    this.context.getString(R.string.enter_selling_value)
                break
            }


            is ValidationException.InValidLocationException -> {
                this.error =
                    this.context.getString(R.string.enter_address)
                break
            }


            is ValidationException.InvalidSubjectException -> {
                this.error =
                    this.context.getString(R.string.please_enter_complaint_text)
                break
            }


            is ValidationException.InValidEmptyCurrentPasswordException -> {
                this.error =
                    this.context.getString(R.string.please_enter_current_password)
                break
            }

            is ValidationException.InValidCurrentPasswordException -> {
//                this.error = this.context.getString(R.string.password_must_have_6_digits_at_least)
                break
            }


            is ValidationException.InValidUserNameException -> {
//                this.error = this.context.getString(R.string.please_enter_user_name)
                break
            }


            is ValidationException.InValidEmptyUserNameTextException -> {
//                this.error = this.context.getString(R.string.please_enter_user_name)
                break
            }


            is ValidationException.InValidLocationNameException -> {
//                this.error = this.context.getString(R.string.enter_address_name)
                break
            }


            is ValidationException.InValidStreetNameException -> {
//                this.error = this.context.getString(R.string.enter_street_name)
                break
            }


            is ValidationException.InValidBuildingNuException -> {
//                this.error = this.context.getString(R.string.enter_building_nu)
                break
            }


            is ValidationException.InValidNationalLocationException -> {
//                this.error = this.context.getString(R.string.enter_national_address)
                break
            }


            is ValidationException.InValidDeliveryCityPriceException -> {
                this.error =
                    this.context.getString(R.string.enter_price)
                break
            }


            is ValidationException.InValidEmptyConfirmationPasswordException -> {
//                this.error = this.context.getString(R.string.please_enter_confirm_password)
                break
            }

            is ValidationException.InValidConfirmationPasswordException -> {
//                this.error = this.context.getString(R.string.please_enter_confirm_password_correnct)
                break
            }

            is ValidationException.InValidEmptyEmailAddressException -> {
//                this.error = this.context.getString(R.string.please_enter_email)
                break
            }

            is ValidationException.InValidEmailAddressException -> {
//                this.error = this.context.getString(R.string.please_enter_valid_email)
                break
            }

            is ValidationException.InValidEmptyTextException -> {
                this.error =
                    this.context.getString(R.string.please_enter_name)
                break
            }

            is ValidationException.InValidTextException -> {
                this.error =
                    this.context.getString(R.string.error_invalid_name)
                break
            }

            is ValidationException.InValidEmptyPasswordException -> {
//                this.error = this.context.getString(R.string.please_enter_password)
                break
            }

            is ValidationException.InValidPasswordException -> {
//                this.error = this.context.getString(R.string.password_must_have_6_digits_at_least)
                break
            }


            is ValidationException.InValidEmptyPhoneException -> {
                this.error =
                    this.context.getString(R.string.please_enter_phone_number)
                break
            }

            is ValidationException.InValidPhoneException -> {
                this.error =
                    this.context.getString(R.string.error_invalid_phone)
                break
            }


            else -> {
                this.error = null
            }
        }
}
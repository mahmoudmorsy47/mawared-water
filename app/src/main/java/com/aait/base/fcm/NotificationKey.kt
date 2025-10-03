package com.aait.base.fcm

object NotificationKey {
    const val NEW_REVIEW = "new_review"
    const val NEW_MESSAGE = "new_message"


    //user order
    const val DELEGATE_CREATED_INVOICE = "delegate_created_invoice"
    const val DELEGATE_ACCEPTED_OFFER = "delegate_accepted_offer"
    const val DELEGATE_FINISHED_ORDER = "delegate_finished_order"
    const val DELEGATE_MADE_OFFER = "delegate_made_offer"
    const val ORDER_INTRANSIT = "order_intransit"
    const val WITHDRAW_ORDER = "withdraw_order"

    //admin messages
    const val ACCOUNT_BLOCK = "block_notify"
    const val ACCOUNT_DELETED = "delete_notify"
    const val ACCEPT_JOIN_REQUEST = "accept_join_request"
}
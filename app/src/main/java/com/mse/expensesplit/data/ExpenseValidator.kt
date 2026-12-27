package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

object ExpenseValidator {
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors {
        val amount = amountText.toLongOrNull()
        return if (amount == null || amount <= 0) {
            ExpenseErrors(amount = "Enter a positive whole-toman amount")
        } else {
            ExpenseErrors()
        }
    }
}
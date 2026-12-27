package com.mse.expensesplit

import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.GroupStore
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GroupStoreRemoveExpenseTest {

    @Before
    fun resetStore() {
        GroupStore.clear()
    }

    @Test
    fun removeExpense_returnsWhetherExpenseWasRemovedAndKeepsOtherExpenses() {
        val group = GroupStore.createGroup("Trip")
        val keptExpense = Expense(
            id = "kept",
            title = "Taxi",
            amount = 90_000L,
            paidById = "sara",
            participantIds = listOf("sara", "ali", "nima")
        )
        val expenseToRemove = Expense(
            id = "remove-me",
            title = "Dinner",
            amount = 60_000L,
            paidById = "ali",
            participantIds = listOf("sara", "ali", "nima")
        )
        GroupStore.addExpense(group.id, keptExpense)
        GroupStore.addExpense(group.id, expenseToRemove)

        val removedExisting = GroupStore.removeExpense(group.id, expenseToRemove.id)
        assertEquals(true, removedExisting)
        assertEquals(
            listOf(keptExpense),
            GroupStore.groupById(group.id)!!.expenses
        )

        val removedUnknown = GroupStore.removeExpense(group.id, "missing-expense")
        assertEquals(false, removedUnknown)
        assertEquals(
            listOf(keptExpense),
            GroupStore.groupById(group.id)!!.expenses
        )
    }
}

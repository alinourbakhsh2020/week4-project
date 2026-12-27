package com.mse.expensesplit

import com.mse.expensesplit.data.Expense
import com.mse.expensesplit.data.GroupStore
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GroupStoreUpdateExpenseTest {

    @Before
    fun resetStoreBeforeTest() {
        GroupStore.clear()
    }

    @After
    fun resetStoreAfterTest() {
        GroupStore.clear()
    }

    @Test
    fun updateExpense_updatesMatchingExpenseAndReturnsFalseForUnknown() {
        val group = GroupStore.createGroup("Trip")
        val keptExpense = Expense(
            id = "kept",
            title = "Taxi",
            amount = 90_000L,
            paidById = "sara",
            participantIds = listOf("sara", "ali", "nima")
        )
        val originalExpense = Expense(
            id = "edit-me",
            title = "Dinner",
            amount = 60_000L,
            paidById = "ali",
            participantIds = listOf("sara", "ali", "nima")
        )
        GroupStore.addExpense(group.id, keptExpense)
        GroupStore.addExpense(group.id, originalExpense)

        val updatedExpense = originalExpense.copy(
            title = "Team dinner",
            amount = 75_000L
        )

        assertEquals(true, GroupStore.updateExpense(group.id, updatedExpense))

        val expensesAfterUpdate = GroupStore.groupById(group.id)!!.expenses
        assertEquals(2, expensesAfterUpdate.size)
        val storedExpense = expensesAfterUpdate.first { it.id == originalExpense.id }
        assertEquals(originalExpense.id, storedExpense.id)
        assertEquals("Team dinner", storedExpense.title)
        assertEquals(75_000L, storedExpense.amount)
        assertEquals(
            listOf(keptExpense),
            expensesAfterUpdate.filter { it.id != originalExpense.id }
        )

        val unknownExpense = Expense(
            id = "missing-expense",
            title = "Unknown",
            amount = 1_000L,
            paidById = "sara",
            participantIds = listOf("sara")
        )
        assertEquals(false, GroupStore.updateExpense(group.id, unknownExpense))
        assertEquals(
            listOf(keptExpense, updatedExpense),
            GroupStore.groupById(group.id)!!.expenses
        )
    }
}

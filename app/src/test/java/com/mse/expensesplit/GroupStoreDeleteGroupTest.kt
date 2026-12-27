package com.mse.expensesplit

import com.mse.expensesplit.data.GroupStore
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class GroupStoreDeleteGroupTest {

    @Before
    fun resetStoreBeforeTest() {
        GroupStore.clear()
    }

    @After
    fun resetStoreAfterTest() {
        GroupStore.clear()
    }

    @Test
    fun deleteGroup_removesExistingGroupAndReturnsFalseForUnknown() {
        val keptGroup = GroupStore.createGroup("Trip")
        val groupToDelete = GroupStore.createGroup("Dinner club")

        assertEquals(true, GroupStore.deleteGroup(groupToDelete.id))
        assertNull(GroupStore.groupById(groupToDelete.id))
        assertEquals(listOf(keptGroup), GroupStore.allGroups())

        assertEquals(false, GroupStore.deleteGroup("missing-group"))
        assertEquals(listOf(keptGroup), GroupStore.allGroups())
    }
}

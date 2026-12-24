package com.example.partyrent

import com.example.partyrent.data.CatalogueDataSource
import com.example.partyrent.ui.screens.Catalogue
import com.example.partyrent.ui.screens.calculateTotal
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    val catalogueList = CatalogueDataSource().loadCataloguePlaces()
    val total = calculateTotal(catalogueList, listOf(1,2))

    @Test
    fun calculateTotalSelected_isCorrect() {
        assertEquals(33000.0, total, 0.01)
    }
}
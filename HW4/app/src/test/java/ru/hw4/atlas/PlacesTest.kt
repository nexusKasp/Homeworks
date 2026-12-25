package ru.hw4.atlas

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlacesTest {
    private val places = Places.all

    @Test
    fun catalogHasTwentyUniqueEntries() {
        assertEquals(20, places.size)
        assertEquals(20, places.map { it.id }.distinct().size)
        assertTrue(places.all { it.title.isNotBlank() })
    }

    @Test
    fun alphabetOrderUsesRussianTitles() {
        val titles = SortRule.ALPHABET.sort(places).map { it.title }
        assertEquals(
            listOf(
                "Алтай", "Байкал", "Владивосток", "Выборг", "Дербент", "Домбай",
                "Казань", "Калининград", "Камчатка", "Кижи", "Кисловодск",
                "Красная Поляна", "Москва", "Рускеала", "Санкт-Петербург", "Сочи",
                "Сулакский каньон", "Териберка", "Чарские пески", "Эльбрус"
            ),
            titles
        )
    }

    @Test
    fun idOrderIsNumericAndAscending() {
        val sorted = SortRule.ID.sort(places.reversed())
        assertEquals((1..20).toList(), sorted.map { it.id })
    }

    @Test
    fun dateOrderIsNewestFirstAcrossYearBoundary() {
        val sorted = SortRule.DATE.sort(places)
        assertEquals("Териберка", sorted.first().title)
        assertEquals("Калининград", sorted.last().title)
        assertTrue(sorted.zipWithNext().all { (a, b) -> a.date >= b.date })
        assertEquals(places.toSet(), sorted.toSet())
    }

    @Test
    fun changingSortDoesNotLoseItemsOrMutateInput() {
        val original = places.toList()
        var visible = places
        for (rule in SortRule.entries) {
            visible = rule.sort(visible)
            assertEquals(original.size, visible.size)
            assertEquals(original.toSet(), visible.toSet())
            assertEquals(original, places)
        }
    }
}

package com.junkfood.seal.download

import com.junkfood.seal.util.DownloadUtil.DownloadPreferences
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class TaskTest {
    @Test
    fun identicalInputsProduceStableTaskIds() {
        val preferences = DownloadPreferences.EMPTY
        val first = Task(url = "https://example.com/video", preferences = preferences)
        val second = Task(url = "https://example.com/video", preferences = preferences)

        assertEquals(first.id, second.id)
    }

    @Test
    fun differentPreferencesWithCollidingHashCodesProduceDifferentTaskIds() {
        val firstPreferences = DownloadPreferences.EMPTY.copy(commandDirectory = "Aa")
        val secondPreferences = DownloadPreferences.EMPTY.copy(commandDirectory = "BB")

        assertEquals(firstPreferences.hashCode(), secondPreferences.hashCode())

        val first = Task(url = "https://example.com/video", preferences = firstPreferences)
        val second = Task(url = "https://example.com/video", preferences = secondPreferences)

        assertNotEquals(first.id, second.id)
    }

    @Test
    fun playlistItemsHaveDifferentTaskIds() {
        val preferences = DownloadPreferences.EMPTY
        val first = Task(
            url = "https://example.com/playlist",
            type = Task.TypeInfo.Playlist(index = 1),
            preferences = preferences,
        )
        val second = Task(
            url = "https://example.com/playlist",
            type = Task.TypeInfo.Playlist(index = 2),
            preferences = preferences,
        )

        assertNotEquals(first.id, second.id)
    }
}

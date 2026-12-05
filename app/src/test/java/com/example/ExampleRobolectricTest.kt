package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.model.UserProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("بونجور", appName)
    }

    @Test
    fun `curriculum has valid units and unique word ids`() {
        val units = FrenchCurriculum.units
        assertEquals(6, units.size)

        val allWords = FrenchCurriculum.allWords
        assertTrue(allWords.size >= 50)
        assertEquals(allWords.size, allWords.map { it.id }.distinct().size)
        allWords.forEach { word ->
            assertTrue(word.french.isNotBlank())
            assertTrue(word.arabicMeaning.isNotBlank())
            assertTrue(word.arabicPhonetic.isNotBlank())
        }
    }

    @Test
    fun `badges unlock based on progress`() {
        val emptyBadges = FrenchCurriculum.buildBadges(UserProgress())
        assertTrue(emptyBadges.none { it.unlocked })

        val activeProgress = UserProgress(
            xp = 250L,
            streakDays = 4L,
            quizzesCompleted = 3L,
            completedLessons = listOf("greetings", "cafe"),
            masteredWords = FrenchCurriculum.allWords.take(12).map { it.id }
        )
        val unlockedBadges = FrenchCurriculum.buildBadges(activeProgress)
        assertTrue(unlockedBadges.all { it.unlocked })
    }
}

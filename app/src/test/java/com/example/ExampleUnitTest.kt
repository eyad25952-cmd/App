package com.example

import com.example.auth.GuestEligibility
import com.example.auth.GuestTrialPolicy
import com.example.data.curriculum.FrenchContentLibrary
import com.example.data.curriculum.FrenchCurriculum
import com.example.data.curriculum.RotationScheduler
import com.example.data.model.ContentDifficulty
import com.example.data.model.UserProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun curriculum_hasValidUnitsAndUniqueWordIds() {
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
    fun badges_unlockBasedOnProgress() {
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

    @Test
    fun dailyChallengesAndVisualVocab_areValid() {
        val challenges = FrenchContentLibrary.dailyChallenges
        assertEquals(3, challenges.size)
        assertEquals(challenges.size, challenges.map { it.id }.distinct().size)
        assertTrue(challenges.all { it.targetCount > 0 && it.bonusXp > 0 })

        val cards = FrenchContentLibrary.visualVocabCards
        assertTrue(cards.size >= 15)
        assertTrue(cards.all { (fr, ar, emoji) ->
            fr.isNotBlank() && ar.isNotBlank() && emoji.isNotBlank()
        })
    }

    @Test
    fun storiesAndMovies_areOrderedEasyMediumHard() {
        val stories = FrenchContentLibrary.stories
        assertEquals(6, stories.size)
        assertEquals(stories.size, stories.map { it.id }.distinct().size)
        val storyOrder = stories.map { it.difficulty.ordinal }
        assertEquals(storyOrder.sorted(), storyOrder)
        assertTrue(stories.any { it.difficulty == ContentDifficulty.EASY })
        assertTrue(stories.any { it.difficulty == ContentDifficulty.MEDIUM })
        assertTrue(stories.any { it.difficulty == ContentDifficulty.HARD })
        stories.forEach { story ->
            assertTrue(story.paragraphs.isNotEmpty())
            assertTrue(story.keyVocabulary.isNotEmpty())
        }

        val movies = FrenchContentLibrary.movies
        assertEquals(9, movies.size)
        assertEquals(movies.size, movies.map { it.id }.distinct().size)
        val movieOrder = movies.map { it.difficulty.ordinal }
        assertEquals(movieOrder.sorted(), movieOrder)
        assertTrue(movies.any { it.difficulty == ContentDifficulty.EASY })
        assertTrue(movies.any { it.difficulty == ContentDifficulty.MEDIUM })
        assertTrue(movies.any { it.difficulty == ContentDifficulty.HARD })
        movies.forEach { movie ->
            assertTrue(movie.usefulQuotes.isNotEmpty())
            assertTrue(movie.year in 1950..2030)
        }
    }

    @Test
    fun guestTrialPolicy_enforcesOneDayFirstTimeOnly() {
        val start = 1_000_000_000L
        val oneDayMs = GuestTrialPolicy.GUEST_TRIAL_DURATION_MS

        assertEquals(
            GuestEligibility.AVAILABLE,
            GuestTrialPolicy.evaluateEligibility(0L, hasEverSignedInGoogle = false, nowMs = start)
        )
        assertEquals(
            GuestEligibility.ACTIVE_TRIAL,
            GuestTrialPolicy.evaluateEligibility(start, hasEverSignedInGoogle = false, nowMs = start + oneDayMs / 2)
        )
        assertEquals(
            oneDayMs / 2,
            GuestTrialPolicy.remainingTrialMs(start, start + oneDayMs / 2)
        )
        assertEquals(
            GuestEligibility.EXPIRED,
            GuestTrialPolicy.evaluateEligibility(start, hasEverSignedInGoogle = false, nowMs = start + oneDayMs)
        )
        assertEquals(
            0L,
            GuestTrialPolicy.remainingTrialMs(start, start + oneDayMs + 10_000L)
        )
        assertEquals(
            GuestEligibility.UNAVAILABLE_RETURNING_USER,
            GuestTrialPolicy.evaluateEligibility(0L, hasEverSignedInGoogle = true, nowMs = start)
        )
    }

    @Test
    fun rotationScheduler_andAllContentCycles_rotateDistinctWordsEvery30Hours() {
        val thirtyHoursMs = 30L * 60L * 60L * 1000L
        assertEquals(thirtyHoursMs, RotationScheduler.ROTATION_INTERVAL_MS)
        assertEquals(0L, RotationScheduler.currentCycleIndex(0L))
        assertEquals(0L, RotationScheduler.currentCycleIndex(thirtyHoursMs - 1L))
        assertEquals(1L, RotationScheduler.currentCycleIndex(thirtyHoursMs))
        assertEquals(2L, RotationScheduler.currentCycleIndex(thirtyHoursMs * 2L))
        assertEquals(1L, RotationScheduler.remainingUntilNextRotationMs(thirtyHoursMs - 1L))
        assertEquals(thirtyHoursMs, RotationScheduler.remainingUntilNextRotationMs(thirtyHoursMs))

        val unitsCycle0 = FrenchCurriculum.getUnitsForCycle(0L)
        val unitsCycle1 = FrenchCurriculum.getUnitsForCycle(1L)
        val unitsCycle2 = FrenchCurriculum.getUnitsForCycle(2L)
        assertEquals(6, unitsCycle0.size)
        assertEquals(6, unitsCycle1.size)
        assertEquals(6, unitsCycle2.size)

        for (i in 0 until 6) {
            val words0 = unitsCycle0[i].words.map { it.id }
            val words1 = unitsCycle1[i].words.map { it.id }
            val words2 = unitsCycle2[i].words.map { it.id }
            val combinedIds = words0 + words1 + words2
            assertEquals(combinedIds.size, combinedIds.distinct().size)
        }

        val active0 = FrenchCurriculum.getActiveWords(0L).map { it.id }.toSet()
        val active1 = FrenchCurriculum.getActiveWords(1L).map { it.id }.toSet()
        val active2 = FrenchCurriculum.getActiveWords(2L).map { it.id }.toSet()
        assertTrue(active0.intersect(active1).isEmpty())
        assertTrue(active1.intersect(active2).isEmpty())
        assertTrue(active0.intersect(active2).isEmpty())

        val visual0 = FrenchContentLibrary.getVisualVocabCards(0L).map { it.first }
        val visual1 = FrenchContentLibrary.getVisualVocabCards(1L).map { it.first }
        val visual2 = FrenchContentLibrary.getVisualVocabCards(2L).map { it.first }
        assertTrue(visual0.size >= 15 && visual1.size >= 15 && visual2.size >= 15)
        assertEquals(
            (visual0 + visual1 + visual2).size,
            (visual0 + visual1 + visual2).distinct().size
        )

        val quote0 = FrenchContentLibrary.getSpotlightQuote(0L)
        val quote1 = FrenchContentLibrary.getSpotlightQuote(1L)
        val quote2 = FrenchContentLibrary.getSpotlightQuote(2L)
        assertTrue(quote0.first.isNotBlank() && quote0.second.isNotBlank())
        assertEquals(3, listOf(quote0.first, quote1.first, quote2.first).distinct().size)
    }
}

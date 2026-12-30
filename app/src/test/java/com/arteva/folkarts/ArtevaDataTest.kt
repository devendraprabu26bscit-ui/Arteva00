package com.arteva.folkarts

import com.arteva.folkarts.data.AppLanguage
import com.arteva.folkarts.data.artevaCategories
import com.arteva.folkarts.data.culturalFacts
import com.arteva.folkarts.data.curatedStories
import com.arteva.folkarts.data.curatedTraditions
import com.arteva.folkarts.data.filterTraditions
import com.arteva.folkarts.data.folkArtQuizQuestions
import com.arteva.folkarts.data.learningConcepts
import com.arteva.folkarts.ui.theme.stringsForLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ArtevaDataTest {

    @Test
    fun traditionsHaveUniqueIdsAndCompleteContent() {
        val ids = curatedTraditions.map { it.id }
        assertEquals("Duplicate tradition IDs found", ids.size, ids.toSet().size)
        assertTrue("Expected at least 14 curated traditions", curatedTraditions.size >= 14)

        curatedTraditions.forEach { art ->
            assertTrue("Blank title for ${art.id}", art.title.isNotBlank())
            assertTrue("Blank origin for ${art.id}", art.origin.isNotBlank())
            assertTrue("Blank history for ${art.id}", art.history.isNotBlank())
            assertTrue("Empty materials for ${art.id}", art.materials.isNotEmpty())
            assertTrue("Blank techniques for ${art.id}", art.techniques.isNotBlank())
            assertTrue("Blank cultural importance for ${art.id}", art.culturalImportance.isNotBlank())
            assertTrue("Missing imageRes for ${art.id}", art.imageRes != 0)
        }
    }

    @Test
    fun allSixRequestedCategoriesHaveMatchingTraditions() {
        val expected = listOf(
            "Painting",
            "Dance",
            "Music",
            "Crafts",
            "Storytelling",
            "Traditional Performance"
        )
        assertEquals(expected, artevaCategories.map { it.name })

        expected.forEach { category ->
            val matches = filterTraditions(curatedTraditions, query = "", category = category)
            assertTrue("Category '$category' returned no results", matches.isNotEmpty())
        }
    }

    @Test
    fun instantSearchRanksNamePrefixFirst() {
        val kolamResults = filterTraditions(curatedTraditions, query = "kol")
        assertTrue(kolamResults.isNotEmpty())
        assertEquals("kolam", kolamResults.first().id)

        val danceResults = filterTraditions(curatedTraditions, query = "kara", category = "Dance")
        assertEquals(1, danceResults.size)
        assertEquals("karagattam", danceResults.first().id)

        val noMatch = filterTraditions(curatedTraditions, query = "zzzznonexistent")
        assertTrue(noMatch.isEmpty())
    }

    @Test
    fun storiesAndLearningConceptsReferenceValidTraditions() {
        val validIds = curatedTraditions.map { it.id }.toSet()
        curatedStories.forEach { story ->
            assertTrue("Story ${story.id} references invalid tradition ${story.traditionId}", story.traditionId in validIds)
            assertTrue("Story ${story.id} has no paragraphs", story.paragraphs.isNotEmpty())
        }
        learningConcepts.forEach { concept ->
            assertTrue("Concept ${concept.id} references invalid tradition", concept.exampleTraditionId in validIds)
        }
        assertTrue(culturalFacts.size >= 8)
    }

    @Test
    fun quizQuestionsAreValid() {
        assertEquals(8, folkArtQuizQuestions.size)
        folkArtQuizQuestions.forEach { q ->
            assertEquals("Question ${q.id} should have 4 options", 4, q.options.size)
            assertTrue("Question ${q.id} correctIndex out of range", q.correctIndex in 0..3)
            assertTrue("Question ${q.id} explanation blank", q.explanation.isNotBlank())
        }
    }

    @Test
    fun englishAndTamilStringsAreCompleteAndDistinct() {
        val en = stringsForLanguage(AppLanguage.ENGLISH)
        val ta = stringsForLanguage(AppLanguage.TAMIL)

        assertTrue(en.tabHome.isNotBlank() && ta.tabHome.isNotBlank())
        assertFalse(en.tabHome == ta.tabHome)
        assertFalse(en.welcomeTitle == ta.welcomeTitle)
        assertFalse(en.settingsTitle == ta.settingsTitle)
        assertFalse(en.savedCollection == ta.savedCollection)
    }
}

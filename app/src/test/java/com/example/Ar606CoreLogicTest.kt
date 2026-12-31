package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.VocabDatabase
import com.example.data.local.UpdateChecker
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class Ar606CoreLogicTest {

    @Test
    fun updateChecker_reportsAr606IdentityAndComparesNumericVersionCode() {
        assertEquals("AR.6.0.6", UpdateChecker.CURRENT_VERSION_NAME)
        assertEquals(606, UpdateChecker.CURRENT_VERSION_CODE)
        assertEquals("AR606", UpdateChecker.CURRENT_RELEASE_ID)

        assertTrue(UpdateChecker.isNewerVersionCode(607, 606))
        assertFalse(UpdateChecker.isNewerVersionCode(606, 606))
        assertFalse(UpdateChecker.isNewerVersionCode(505, 606))

        assertTrue(UpdateChecker.isNewerVersion("AR.6.0.7", "AR.6.0.6"))
        assertFalse(UpdateChecker.isNewerVersion("AR.6.0.6", "AR.6.0.6"))
        assertFalse(UpdateChecker.isNewerVersion("AR.5.0.5", "AR.6.0.6"))
    }

    @Test
    fun vocabDatabase_loadsCleanUniqueEntriesAcross30Topics() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val words = VocabDatabase.ensureLoaded(context)

        assertEquals(712, words.size)

        val uniqueEnglish = words.map { it.english.lowercase() }.toSet()
        assertEquals("Expected zero duplicate English entries", words.size, uniqueEnglish.size)

        val topics = words.map { it.category }.toSet()
        assertEquals("Expected all 30 exact topics", 30, topics.size)

        val brokenRegex = Regex("আমি পারি:|আমি দরকার:|অবশ্যই করতে হবে:|—|\\(আমার")
        val brokenCount = words.count { item ->
            brokenRegex.containsMatchIn(item.banglaMeaning) ||
                brokenRegex.containsMatchIn(item.exampleBn)
        }
        assertEquals("Expected zero broken Bangla fragments", 0, brokenCount)
    }
}

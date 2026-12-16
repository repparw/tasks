package org.tasks.input

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TitleDateLocaleTest {
    private val now = LocalDateTime(2026, 12, 16, 10, 15)
    private val tomorrow = LocalDate(2026, 12, 17)
    private val cases = mapOf(
        "tomorrow" to (tomorrow to null),
        "tomorrow_at_9am" to (tomorrow to LocalTime(9, 0)),
        "in_three_days" to (LocalDate(2026, 12, 19) to null),
        "literal" to null,
    )

    private fun examples(tag: String): Map<String, String> {
        val file = requireNotNull(javaClass.getResource("/title-dates/$tag.json"))
        val examples = Json.decodeFromString<Map<String, String>>(file.readText())
        assertEquals(tag, cases.keys, examples.keys)
        return examples
    }

    private fun splitExample(text: String): Pair<String, IntRange?> {
        val marker = Regex("""\[\[([^\[\]]+)]]""").find(text)
        val input = marker?.let { text.replaceRange(it.range, it.groupValues[1]) } ?: text
        require('[' !in input && ']' !in input) { text }
        val range = marker?.let { it.range.first until it.range.first + it.groupValues[1].length }
        require((range?.let(input::removeRange) ?: input).isNotBlank()) { text }
        return input to range
    }

    @Test
    fun draftExamplesHaveOneMarkedDateOrAnUnmarkedLiteralTitle() {
        for (tag in listOf("ar", "de", "fr", "hi", "id", "ja", "ko", "nl", "pl", "pt-BR", "ru", "tr", "zh-CN")) {
            for ((key, text) in examples(tag)) {
                val (_, range) = splitExample(text)
                assertEquals("$tag $text", cases.getValue(key) != null, range != null)
            }
        }
    }

    @Test
    fun supportedLanguagesMatchTheMarkedTextAndDueDate() {
        for (tag in listOf("en", "es")) {
            for ((key, text) in examples(tag)) {
                val (input, range) = splitExample(text)
                val expected = cases.getValue(key)
                val actual = parseTitleDate(input, tag, now)
                if (expected == null) {
                    assertNull(range)
                    assertNull(text, actual)
                } else {
                    assertEquals(text, TitleDate(requireNotNull(range), expected.first, expected.second), actual)
                }
            }
        }
    }
}

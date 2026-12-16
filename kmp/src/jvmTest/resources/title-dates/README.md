# Review task titles in your language

These are draft examples. English and Spanish run against the prototype. The other files are checked for structure only. Adding a file does not enable parsing.

Assume it is Wednesday, December 16, 2026 at 10:15 in your local time. Write what you would actually type. The task can be different in each language.

| Key | Expected result |
| --- | --- |
| `tomorrow` | December 17 with no time |
| `tomorrow_at_9am` | December 17 at 09:00 |
| `in_three_days` | December 19 with no time |
| `literal` | Keep the whole title and leave the due date empty |

Put `[[` and `]]` around exactly the words that should disappear on save. The app never sees the brackets. For example, `Llamar a Ana [[mañana]]` should save as `Llamar a Ana`. Use natural word order, including dates at the start. Leave the literal example unmarked. Try a title where a date word has another meaning.

When reviewing someone else's examples, check the title left after removal as well as the date. If the wording allows two readings, describe both and suggest a clearer example. Include your region when it changes the meaning.

For this experiment, add the language tag to the draft list in `TitleDateLocaleTest`. Move it to the parser checks when the implementation supports it. Run `./gradlew :kmp:jvmTest --tests '*TitleDateLocaleTest'` from the repository root.

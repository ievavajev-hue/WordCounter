package com.example.wordcounter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Counts different text metrics.
 * - Sentences: REGEX (counts chunks ending in '.', '!' or '?')
 * - Numbers:   REGEX (integer or decimal with '.' or ',')
 * - Words:     NON-REGEX (separators: space, comma, dot)
 * - Chars:     NON-REGEX (all characters, including spaces & punctuation)
 */
public final class TextMetricsCounter {

    // REGEX patterns
    private static final Pattern SENTENCE_PATTERN =
            Pattern.compile("[^.!?]+[.!?]"); // sequences ending with ., !, or ?

    private static final Pattern NUMBER_PATTERN =
            Pattern.compile("\\b\\d+(?:[.,]\\d+)?\\b"); // 123, 45.6, 45,6

    private TextMetricsCounter() { /* no instances */ }

    public static int count(String text, MetricType type) {
        if (text == null) return 0;

        switch (type) {
            case SENTENCES:
                return countSentencesRegex(text);
            case NUMBERS:
                return countNumbersRegex(text);
            case WORDS:
                return countWordsNoRegex(text);
            case CHARS:
                return countCharsNoRegex(text);
            default:
                return 0;
        }
    }

    // === REGEX implementations ===
    private static int countSentencesRegex(String text) {
        Matcher m = SENTENCE_PATTERN.matcher(text);
        int c = 0;
        while (m.find()) c++;
        // edge case: text without terminal punctuation but non-empty content
        // Treat as 1 sentence if there's at least one letter/number and no counted matches.
        if (c == 0 && text.trim().length() > 0) {
            // If it has at least one non-separator character, consider it one sentence
            if (text.matches(".*\\w+.*")) return 1;
        }
        return c;
    }

    private static int countNumbersRegex(String text) {
        Matcher m = NUMBER_PATTERN.matcher(text);
        int c = 0;
        while (m.find()) c++;
        return c;
    }

    // === NON-REGEX implementations ===
    // Words are separated by spaces, commas, or dots (per requirements).
    private static int countWordsNoRegex(String text) {
        if (text.isEmpty()) return 0;

        char[] chars = text.toCharArray();
        boolean inWord = false;
        int count = 0;

        for (char ch : chars) {
            if (isWordSeparator(ch)) {
                if (inWord) {
                    inWord = false;
                }
            } else {
                if (!inWord) {
                    inWord = true;
                    count++;
                }
            }
        }
        return count;
    }

    private static boolean isWordSeparator(char ch) {
        return ch == ' ' || ch == ',' || ch == '.';
    }

    private static int countCharsNoRegex(String text) {
        // Count every character including spaces and punctuation
        return text.length();
    }
}

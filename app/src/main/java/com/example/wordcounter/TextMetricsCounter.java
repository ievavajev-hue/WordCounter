package com.example.wordcounter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TextMetricsCounter {

    // Patterns to find sentences and numbers using filter
    private static final Pattern SENTENCE_PATTERN =
            Pattern.compile("[^.!?]+[.!?]");
    private static final Pattern NUMBER_PATTERN =
            Pattern.compile("\\b\\d+(?:[.,]\\d+)?\\b");

    // Private constructor to prevent creating objects
    private TextMetricsCounter() { }

    // Main method to count selected metric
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

    // Counts sentences using filter
    private static int countSentencesRegex(String text) {
        Matcher m = SENTENCE_PATTERN.matcher(text);
        int count = 0;
        while (m.find()) count++;

        // If no punctuation but has words, count as 1 sentence
        if (count == 0 && text.trim().length() > 0 && text.matches(".*\\w+.*"))
            return 1;
        return count;
    }

    // Counts numbers using filter
    private static int countNumbersRegex(String text) {
        Matcher m = NUMBER_PATTERN.matcher(text);
        int count = 0;
        while (m.find()) count++;
        return count;
    }

    // Counts words separated by spaces, commas, or dots
    private static int countWordsNoRegex(String text) {
        if (text.isEmpty()) return 0;

        char[] chars = text.toCharArray();
        boolean inWord = false;
        int count = 0;

        for (char ch : chars) {
            if (isWordSeparator(ch)) {
                if (inWord) inWord = false;
            } else {
                if (!inWord) {
                    inWord = true;
                    count++;
                }
            }
        }
        return count;
    }

    // Defines what counts as a word separator
    private static boolean isWordSeparator(char ch) {
        return ch == ' ' || ch == ',' || ch == '.';
    }

    // Counts all characters, including spaces and punctuation
    private static int countCharsNoRegex(String text) {
        return text.length();
    }
}

package com.example.wordcounter;

import android.content.Context;

// Types of metrics we can count
public enum MetricType {
    SENTENCES,
    WORDS,
    CHARS,
    NUMBERS;

    // Maps Spinner text to value
    public static MetricType fromDisplayName(Context ctx, String displayName) {
        if (displayName == null) return null;

        String sSentences = ctx.getString(R.string.metric_sentences);
        String sWords = ctx.getString(R.string.metric_words);
        String sChars = ctx.getString(R.string.metric_chars);
        String sNumbers = ctx.getString(R.string.metric_numbers);

        if (displayName.equals(sSentences)) return SENTENCES;
        if (displayName.equals(sWords)) return WORDS;
        if (displayName.equals(sChars)) return CHARS;
        if (displayName.equals(sNumbers)) return NUMBERS;

        return null;
    }
}

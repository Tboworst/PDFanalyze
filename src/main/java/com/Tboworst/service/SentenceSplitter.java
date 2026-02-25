package com.Tboworst.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SentenceSplitter {

    public List<String> splitIntoSentences(String text) {
        List<String> sentences = new ArrayList<>();

        if (text == null || text.isEmpty()) {
            return sentences;
        }

        // Simple split on period + whitespace and newlines
        String[] raw = text.split("[\\.\\n]+");
        for (String part : raw) {
            String s = part.trim();
            if (!s.isEmpty()) {
                sentences.add(s);
            }
        }
        return sentences;
    }
}

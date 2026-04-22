package com.edusys.core.utils;

import java.text.Normalizer;
import java.util.regex.Pattern;

public class StringUtils {

    /**
     * Normalizes a string by removing accents, converting to lowercase, 
     * replacing spaces with underscores, and removing special characters.
     * Useful for generating usernames and emails.
     */
    public static String normalize(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        // Remove accents
        String nfdNormalizedString = Normalizer.normalize(input, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String result = pattern.matcher(nfdNormalizedString).replaceAll("");

        // Handle the 'Ä‘' character separately as it's not fully handled by NFD
        result = result.replace("Ä‘", "d").replace("Ä", "D");

        // Convert to lowercase, remove special characters, and replace spaces with underscores
        return result.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", "")
                .trim()
                .replaceAll("\\s+", "_");
    }

    public static String toSlug(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        
        String normalized = normalize(input);
        return normalized.replaceAll("_", "-");
    }
}

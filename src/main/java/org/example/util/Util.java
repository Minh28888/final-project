package org.example.util;

public class Util {
    /**
     * Converts each word in a string to title case, words are separated by a space
     *
     * @param str the original string
     * @return the string in title case
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.length() > 0) {
                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }
}

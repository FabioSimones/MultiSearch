package dev.fabiosimones.utils;

import java.text.Normalizer;

public class TextUtils {
    public static String normalize(String text) {
        if (text == null) return "";

        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "") // remove acentos
                .toLowerCase()
                .trim();
    }
}

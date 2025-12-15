package org.example;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {

    }

    public static String Szyfrowanie(String tekst, int klucz) {
        tekst = tekst.toLowerCase();
        char[] charArray = tekst.toCharArray();
        for (int i = 0; i < tekst.length(); i++) {
            if (charArray[i]+klucz < 122 && charArray[i] != ' ') {
                charArray[i] = (char) (charArray[i] + klucz);
            } else if (charArray[i]+klucz > 122 && charArray[i] != ' ') {
                charArray[i] = (char) (charArray[i] + klucz - 26);
            }
        }
        return new String(charArray);
    }
}
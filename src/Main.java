// Alex Cai - Y11 CS Lab 1.5 (iteration) - Main

import java.util.Scanner;

public class Main {

    // 1. parenthesesCheck
    public static boolean parenthesesCheck(String s) {
        // Declare and initialise two variables for counting the number of open and closed brackets respectively
        int openCount = 0;
        int closeCount = 0;
        for (int i = 0; i < s.length(); i++) { // Iterate through each character in the string
            if (s.charAt(i) == '(') {
                openCount++; // Increment the open count by one
            } else if (s.charAt(i) == ')') {
                closeCount++; // Increment the closed count by one
            }
            // Check if a closed bracket has appeared before an open bracket
            if (closeCount > openCount) {
                return false;
            }
        }
        // Check if the number of open brackets is equal to the number of closed brackets
        if (closeCount == openCount) {
            return true;
        } else {
            return false;
        }
    }

    // 2. reverseInteger
    public static String reverseInteger(int n) {
        String intAsString = n + ""; // Convert the integer input into a string
        String result = ""; // Declare and initialise a string for the result
        for (int i = 0; i < intAsString.length(); i++) {
            result += intAsString.charAt(intAsString.length() - 1 - i); // Append the next character
        }
        return result;
    }


    // 3. encryptThis
    public static String encryptThis(String input) {
        String result = ""; // Create a variable for storing the result
        String word; // Declare a variable that will store the current word
        int beginIndex = 0; // Declare and initialise a variable storing the beginning index of the current word
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == ' ') {
                word = input.substring(beginIndex, i); // Select the current word
                result += encryptWord(word); // Encrypt the current word
                result += " ";
                beginIndex = i + 1; // Update the beginning index of the current word
            }
        }
        word = input.substring(beginIndex); // Select the final word
        result += encryptWord(word); // Encrypt the final word
        return result;
    }

    public static String encryptWord(String input) {
        int firstChar = input.charAt(0); // Convert the first character to its integer equivalent
        String secondChar = input.charAt(input.length() - 1) + ""; // The second character is the last character of the string
        String lastChar = input.charAt(1) + ""; // The last character is the second character of the string

        // Return the encrypted word
        if (input.length() == 2) {
            return (firstChar + lastChar);
        } else if (input.length() == 3) {
            return (firstChar + secondChar + lastChar);
        } else if (input.length() == 4) {
            return (firstChar + secondChar + input.charAt(2) + lastChar);
        }
        return (firstChar + secondChar + input.substring(2, input.length() - 1) + lastChar);
    }


    // 4. decipherThis
    public static String decipherThis(String input) {
        String result = ""; // Create a variable for storing the result
        String word; // Declare a variable that will store the current word
        int beginIndex = 0; // Declare and initialise a variable storing the beginning index of the current word
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == ' ') {
                word = input.substring(beginIndex, i); // Select the current word
                result += decryptWord(word); // Decrypt the current word
                result += " ";
                beginIndex = i + 1; // Update the beginning index of the current word
            }
        }
        word = input.substring(beginIndex); // Select the final word
        result += decryptWord(word); // Decrypt the final word
        return result;
    }

    public static String decryptWord(String input) {
        // Find the final index of the number part
        int index = 0;
        while (index < input.length() && Character.isDigit(input.charAt(index))) {
            index++;
        }

        String numberPart = input.substring(0, index); // Cut off the number part of the encrypted string
        int value = Integer.parseInt(numberPart); // Convert the number part to an integer
        String firstLetter = (char) value + ""; // Find the equivalent character
        String letterPart = input.substring(index); // Cut of the letter part of the encrypted string
        String secondLetter = letterPart.charAt(letterPart.length() - 1) + ""; // The second character is the last character of the string
        String lastLetter = letterPart.charAt(0) + ""; // The last character is the second character of the string

        // Return the decrypted word
        if (letterPart.length() == 1) {
            return (firstLetter + letterPart);
        } else if (letterPart.length() == 2) {
            return (firstLetter + secondLetter + lastLetter);
        } else if (letterPart.length() == 3) {
            return (firstLetter + secondLetter + letterPart.charAt(1) + lastLetter);
        }
        return (firstLetter + secondLetter + letterPart.substring(1, letterPart.length() - 1) + lastLetter);
    }

}

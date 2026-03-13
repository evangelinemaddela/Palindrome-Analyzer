# Palindrome Analyzer

## Aim of the Project
The aim of this project is to build a simple command-line Java application that analyzes a word or sentence and determines whether it is a palindrome. The program also provides useful text statistics such as word count and character count while handling sentences with spaces, punctuation, and mixed letter cases.

---

## Concepts Used
This project demonstrates the use of several important Java concepts:

- String manipulation
- StringBuilder for reversing text
- Regular expressions using `replaceAll()`
- Conditional logic
- Loops and menu-driven programs
- Scanner class for user input
- Basic program structuring using methods

---

## Features

- Menu-driven interface for easy interaction
- Accepts both single words and full sentences
- Detects palindromes while ignoring spaces, punctuation, and letter case
- Displays reversed version of the input text
- Counts the number of words in the sentence
- Counts characters while ignoring spaces and symbols
- Allows the user to run multiple analyses without restarting the program

---

## How It Works & What It Solves

The user is presented with a simple menu where they can choose to analyze text or exit the program.

When a user enters text, the program:

1. Reverses the input using `StringBuilder`.
2. Cleans the text by removing spaces and non-letter characters using a regular expression.
3. Converts the text to lowercase to make the comparison case-insensitive.
4. Compares the cleaned text with its reversed version to determine if it is a palindrome.
5. Counts the total number of words using the `split()` method.
6. Counts characters excluding spaces and symbols.

This project demonstrates how string processing can be used to analyze and transform user input in real-world scenarios.

---

## Challenges Faced

One of the main challenges was ensuring that the palindrome detection worked not only for single words but also for complete sentences. Sentences often include spaces, punctuation, and mixed letter cases which can break a direct comparison.

This issue was solved by preprocessing the text using a regular expression to remove non-alphabetic characters and converting the text to lowercase before performing the palindrome comparison.

Another challenge was handling user input correctly in a menu-driven program while managing newline characters when switching between `nextInt()` and `nextLine()`.

---

## Author

Evangeline Maddela

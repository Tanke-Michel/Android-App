#!/usr/bin/env kotlin

val words = listOf("apple", "cat", "banana", "dog", "elephant")

val wordLengthMap = words.associateWith { it.length }

wordLengthMap
    .filter { (_, length) -> length > 4 }
    .forEach { (word, length) -> println("$word has length $length") }
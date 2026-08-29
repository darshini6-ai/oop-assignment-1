# OOP Innovative Assignment-I

## Course Details

**Course Code:** 25HCS32T
**Course Name:** Object Oriented Programming
**Department:** CSE (AI & ML)
**Batch:** 19
**Year/Semester:** II / III
**Section:** A
---

# Problem A — Music Streaming

## Problem Statement

Write a Java program to create a class for a music streaming scenario: `Song` class (`title`, `artist`) with a constructor.

Subclass `RemixSong` adds attribute `originalArtist`. Override `play()` to show all details.

## OOP Concepts Used

* Class and Object
* Constructor
* Inheritance
* Method Overriding
* `extends`
* `super()`
* `@Override`

## Class Structure

```text
Song
  |
  | extends
  ↓
RemixSong
```

### Song

Attributes:

* `title`
* `artist`

### RemixSong

Additional attribute:

* `originalArtist`

The `RemixSong` class inherits `title` and `artist` from `Song` and overrides the `play()` method to display all song details.

## Sample Data

* **Title:** Blinding Lights Remix
* **Artist:** DJ Max
* **Original Artist:** The Weeknd

## Sample Output

```text
Title: Blinding Lights Remix
Artist: DJ Max
Original Artist: The Weeknd
```

---

# Problem B — Favorites Playlist

## Problem Statement

Define an abstract class `Playlist` with abstract method `shufflePlay()`. Extend it with a class `FavoritesPlaylist`.

## OOP Concepts Used

* Abstract Class
* Abstract Method
* Inheritance
* Method Overriding
* `extends`
* `@Override`

## Class Structure

```text
Playlist (Abstract Class)
          |
          | extends
          ↓
FavoritesPlaylist
```

The `Playlist` class contains the abstract method `shufflePlay()`.

The `FavoritesPlaylist` class extends `Playlist` and provides the implementation of `shufflePlay()`.

## Sample Playlist

1. Blinding Lights Remix
2. Shape of You
3. Perfect

## Sample Output

```text
Playing favorite songs in shuffle mode.
1. Blinding Lights Remix
2. Shape of You
3. Perfect
```

---

# Problem C — Invalid Duration Exception

## Problem Statement

Create a custom exception `InvalidDurationException`, thrown when a song's duration is zero or negative.

## OOP Concepts Used

* Custom Exception
* Exception Handling
* `Exception`
* `throw`
* `throws`
* `try-catch`

## Exception Condition

The program checks the song duration.

```text
Duration > 0
    ↓
Valid duration

Duration <= 0
    ↓
InvalidDurationException
```

## Test Case

**Duration:** `0` seconds

## Sample Output

```text
Exception: Song duration must be greater than zero.
```

---

# Project Structure

```text
oop-assignment-1/
│
├── src/
│   ├── ProblemA.java
│   ├── ProblemB.java
│   └── ProblemC.java
│
├── README.md
└── .gitignore
```

---

# How to Run

This project uses **Java 21**.

## Problem A

Compile:

```bash
javac src/ProblemA.java
```

Run:

```bash
java -cp src ProblemA
```

## Problem B

Compile:

```bash
javac src/ProblemB.java
```

Run:

```bash
java -cp src ProblemB
```

## Problem C

Compile:

```bash
javac src/ProblemC.java
```

Run:

```bash
java -cp src ProblemC
```

---

# Git Commit History

The project was developed incrementally using Git.

The repository contains meaningful commits for:

* Problem A — Music streaming inheritance
* Problem B — Abstract playlist
* Problem C — Custom duration exception
* Git configuration and cleanup

---

# Summary

This assignment demonstrates important Object-Oriented Programming concepts in Java through a music streaming scenario:

* **Problem A:** Inheritance and Method Overriding
* **Problem B:** Abstract Class and Abstract Method
* **Problem C:** Custom Exception and Exception Handling

The programs are written, compiled, and tested using Java 21.
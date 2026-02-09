# Contact Manager Project

**Submitted by:** Farangiz B.
**Submission Date:** 19th February 2026

## Description
This is a Contact Manager application implemented in Java using ArrayList. 
It allows storing contacts with name, phone, and email, and supports:

- Linear search for contacts by name
- Bubble sort contacts by name
- Merge sort contacts by name
- Binary search for contacts (works on sorted data)

## Files
- Contact.java     -> Stores contact information
- ContactManager.java -> Manages contacts (add, search, sort)
- Main.java        -> Runs the application

## How to Run
1. Compile all Java files:
   `javac *.java`
2. Run the program:
   `java Main`

(Optional) To run as a JAR:
1. Create manifest.txt with `Main-Class: Main`
2. Build JAR:
   `jar cfm ContactManager.jar manifest.txt *.class`
3. Run JAR:
   `java -jar ContactManager.jar`
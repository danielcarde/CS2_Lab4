# Lab 4: Artist List Processing


A Java lab that processes artist records with custom list and node classes.


## Highlights
Models artists with an Artist class.
Uses ArtistList and Node classes.
Reads input from text.txt.
Produces or compares output through output.txt.


## Overview
Lab 4 continues linked-structure practice using artist data. The program reads artist records, stores them in a custom list structure, and runs operations through a Runner class.
The lab reinforces object modeling, linked nodes, and file-backed testing.


## Why This Project
This project helps make data structures less abstract by applying them to real records. It also gives practice organizing a multi-class Java assignment.


## Usage
Compile: Compile all files with javac *.java.
Run: Execute the program with java Runner.
Run from the repository root and supply text.txt when prompted for an input filename. The export operation writes output.txt; it is generated output rather than a required input.


## Installation
Ensure you have the Java Development Kit (JDK) installed on your system.
Open a terminal in the lab folder before compiling so the program can find any required local text files.


## Architecture
File Structure: The project contains Artist.java, ArtistList.java, Node.java, Runner.java, text.txt, and output.txt.
Components: Runner.java controls execution, Artist.java models data, and ArtistList.java with Node.java manages the list.


## Future Improvements
Existing operations include search, insertion, removal, swapping, talent filtering and export. Add assertions for head/tail updates and invalid indices before relying on these operations.
Improve output comparison or reporting.
Add unit tests for ArtistList behavior.


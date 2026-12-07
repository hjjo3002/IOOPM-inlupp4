## inlupp 3 for IOOPM course 
This is a symbolic calculator created as part of the course Imperativ och objektorienterad programmeringsmetodik (1DL221), HT2026.


# The project contains:

An ast (abstract syntax tree): Represents symbolic expressions using hierarchy of expressions. 

A parser: Converts user input into a symbolic expression

A runner(Calculator): The main program that puts these two concepts togheter to create a symbolic calculator. 

A testfile Contains tests for printing, equality and evalutaiton of expressions. 

# Requirements 

Java JDK
GNU make


# running 

Run calculator: Make run
Compile all: Make all
Run testfile: Make test

# design choices 
The calculator uses inheritence and polymorphism to represent vaules and evaluate them. Varibles are stored in a hashmap. Commands use singleton pattern. Exceptions handle all invalid inputs and assignments. 

# cleaning files

to remove compiled files use make clean 
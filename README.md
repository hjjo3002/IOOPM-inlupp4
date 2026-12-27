## Inlupp 4 – IOOPM
This is a symbolic calculator developed as part of the course Imperativ och objektorienterad programmeringsmetodik (1DL221), HT2026, and an extension of Inlupp 3.

# Requirements and running
Java JDK, GNU Make and JUnit 5 (included in lib/).
Compile: make all
Run calculator: make run
Run tests: make test
Run unit tests: make unittest
Run system tests: make systemtest
Remove compiled files: make clean


# Design choices and usage
The calculator uses inheritance and polymorphism, the Visitor pattern with double dispatch, and singleton commands. Exceptions are used to handle invalid expressions and assignments.
Scopes and conditionals

Scope: A scope is declared with curly brackets e.g. {3=x} and are nestable so {{1=x}=y}=x is a valid expression.  

Conditionals: if/else statments are written like e.g. if 3>2 {10} else {100} where only the taken branch is evaluated. 

Functions: Are defined using the function and end commands, for example:
function max(x,y)
if x>y {x} else {y}
end
max(3,4) returns 4. 

Functions are able to be called recursivley e.g: 
function factorial(n)
  n - 1 = m
  if n > 1 { factorial(m) * n } else { 1 }
end
factorial(3) returns 6



JUNIT = lib/junit-platform-console-standalone-1.8.1.jar

all: 
	javac -d classes Test.java $$(find org -name "*.java")

test: all 
	java -cp classes Test 

clean: 
	rm -rf classes
	find . -name "*.class" -type f -delete
	
run: all
	java -cp classes org.ioopm.calculator.Calculator.Calculator

systemtest: all
	java -cp classes org.ioopm.calculator.Calculator.Calculator < systemtests/Input.txt > systemtests/Output.txt 2>&1
	diff -u systemtests/Expected.txt systemtests/Output.txt

unittest: all
	javac -cp classes:$(JUNIT) -d classes AstTests.java ParserTests.java
	java -jar $(JUNIT) --class-path classes --select-class AstTests --select-class ParserTests

.PHONY: all clean test run systemtest
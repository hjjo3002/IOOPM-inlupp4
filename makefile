
all: 
	javac -d classes Test.java $$(find org -name "*.java")

test: all 
	java -cp classes Test

clean: 
	rm -rf classes
	find . -name "*.class" -type f -delete
	
run: all
	java -cp classes org.ioopm.calculator.Calculator.Calculator

.PHONY: all clean test run
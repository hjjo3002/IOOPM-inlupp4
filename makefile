JUNIT = lib/junit-platform-console-standalone-1.8.1.jar

all: 
	javac -d classes $$(find org -name "*.java")


clean: 
	rm -rf classes
	find . -name "*.class" -type f -delete
	
run: all
	java -cp classes org.ioopm.calculator.Calculator.Calculator

systemtest: all
	java -cp classes org.ioopm.calculator.Calculator.Calculator < systemtests/Input.txt > systemtests/Output.txt 2>&1
	diff -u systemtests/Expected.txt systemtests/Output.txt

test: all
	javac -cp classes:$(JUNIT) -d classes tests/*Tests.java
	java -jar $(JUNIT) --class-path classes --scan-class-path

.PHONY: all clean test run systemtest
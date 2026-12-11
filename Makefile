JUNIT = lib/junit.jar

.PHONY: clean run systemtest 

all:
	mkdir -p classes
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java
	javac -d classes -sourcepath src src/org/ioopm/calculator/tests/Test.java
	javac -cp classes:$(JUNIT) -d classes -sourcepath src src/org/ioopm/calculator/tests/ASTTest.java
	javac -cp classes:$(JUNIT) -d classes -sourcepath src src/org/ioopm/calculator/tests/ParserTest.java

run:
	java -cp classes org.ioopm.calculator.Calculator

systemTest:
	java -cp classes org.ioopm.calculator.Calculator < src/org/ioopm/calculator/tests/input.txt >src/org/ioopm/calculator/tests/output.txt
	diff  src/org/ioopm/calculator/tests/output.txt src/org/ioopm/calculator/tests/expected_output.txt

ASTTest: all
	java -jar $(JUNIT) execute --class-path classes --select-class org.ioopm.calculator.tests.ASTTest

ParserTest: all
	java -jar $(JUNIT) execute --class-path classes --select-class org.ioopm.calculator.tests.ParserTest

test:
	make ASTTest
	make ParserTest
	make systemTest

clean:
	rm -rf classes src/org/ioopm/calculator/tests/output.txt

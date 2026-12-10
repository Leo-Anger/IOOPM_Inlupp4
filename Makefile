all:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java
	javac -d classes -sourcepath src src/org/ioopm/calculator/Test.java

run:
	java -cp classes org.ioopm.calculator.Calculator

test:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Test.java

JUNIT = lib/junit.jar

.PHONY: ASTtest

ASTtest:
	mkdir -p classes
	javac -cp classes:$(JUNIT) -d classes -sourcepath src src/org/ioopm/calculator/ASTTest.java
	java -jar $(JUNIT) execute --class-path classes --select-class org.ioopm.calculator.ASTTest

testrun:
	java -ea -cp classes org.ioopm.calculator.Test

testrun2:
	java -ea -cp classes org.ioopm.calculator.Test2

clean:
	rm -rf classes

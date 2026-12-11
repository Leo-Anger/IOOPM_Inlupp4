package org.ioopm.calculator.tests;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.BeforeEach;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {
    private Environment env;

    @BeforeEach
    void setUp() {
        env = new Environment();
    }

    @Nested
    class ParserTests {
        private Variable v;
        private Constant c1;
        private Constant c2;
        private CalculatorParser parser;
       

        @BeforeEach
        void setUp() {
            v = new Variable("x");
            c1 = new Constant(5);
            c2 = new Constant(10);
            parser = new CalculatorParser();
        }

        @Nested
        class BasicTests{
            @Test
            void testAddition() throws IOException {
                Addition add = new Addition(c1, c2);
                assertTrue(add.equals(parser.parse(add.toString(), env)));
            }

            @Test
            void testSubtraction() throws IOException {
                Subtraction subtract = new Subtraction(c1, c2);
                assertTrue(subtract.equals(parser.parse(subtract.toString(), env)));
            }

            @Test
            void testMultiplication() throws IOException {
                Multiplication multiply = new Multiplication(c1, c2);
                assertTrue(multiply.equals(parser.parse(multiply.toString(), env)));
            }

            @Test
            void testDivision() throws IOException {
                Division divide = new Division(c1, c2);
                assertTrue(divide.equals(parser.parse(divide.toString(), env)));
            }

            @Test
            void testSin() throws IOException {
                Sin sin = new Sin(c1);
                assertTrue(sin.equals(parser.parse(sin.toString(), env)));
            }

            @Test
            void testCos() throws IOException {
                Cos cos = new Cos(c1);
                assertTrue(cos.equals(parser.parse(cos.toString(), env)));
            }

            @Test
            void testExp() throws IOException {
                Exp exp = new Exp(c1);
                assertTrue(exp.equals(parser.parse(exp.toString(), env)));
            }

            @Test
            void testLog() throws IOException {
                Log log = new Log(c1);
                assertTrue(log.equals(parser.parse(log.toString(), env)));
            }

            @Test
            void testNegation() throws IOException {
                Negation negation = new Negation(c1);
                assertTrue(negation.equals(parser.parse(negation.toString(), env)));
            }   
        }

        @Nested
        class NestedTests{

            @Test
            void testNestedAddition() throws IOException {
                Addition add = new Addition(c1, new Addition(c2, c1));
                assertTrue(add.equals(parser.parse(add.toString(), env)));
            }

            @Test
            void testNestedSubtraction() throws IOException {
                Subtraction sub = new Subtraction(c1, new Subtraction(c2, c1));
                assertTrue(sub.equals(parser.parse(sub.toString(), env)));
            }

            @Test
            void testNestedSubAdd() throws IOException {
                Subtraction sub = new Subtraction(c1, new Addition(c2, c1));
                assertTrue(sub.equals(parser.parse(sub.toString(), env)));
            }

            @Test
            void testBinaryWithUnaryOperands() throws IOException {
                Addition add = new Addition(new Sin(c1), new Cos(c2));
                assertTrue(add.equals(parser.parse(add.toString(), env)));
            }

            @Test
            void testUnaryAroundBinaryExpression() throws IOException {
                Log log = new Log(new Multiplication(c1, c2));
                assertTrue(log.equals(parser.parse(log.toString(), env)));
            }

            @Test
            void testNestedUnaryAndBinaryExpressions() throws IOException {
                Exp exp = new Exp(new Negation(new Subtraction(c2, c1)));
                assertTrue(exp.equals(parser.parse(exp.toString(), env)));
            }

            @Test
            void testMixedPrecedenceWithUnaryTerms() throws IOException {
                Addition add = new Addition(
                    new Multiplication(new Sin(c1), c2),
                    new Log(new Division(c2, c1))
                );
                assertTrue(add.equals(parser.parse(add.toString(), env)));
            }

            @Test
            void testUnaryFunctionsAroundBinaryExpressions() throws IOException {
                Multiplication multiply = new Multiplication(
                    new Sin(new Subtraction(c1, c2)),
                    new Exp(new Addition(c2, c1))
                );
                assertTrue(multiply.equals(parser.parse(multiply.toString(), env)));
            }
        }

        @Nested
        class EdgeCaseTests{
            
            @Test
            void testMultipleNegations() throws IOException {
                Negation negation = new Negation(new Negation(new Negation(v)));
                assertTrue(negation.equals(parser.parse(negation.toString(), env)));
            }

            @Test
            void testNestedDivisions() throws IOException {
                Division division = new Division(v, new Division(c2, c1));
                assertTrue(division.equals(parser.parse(division.toString(), env)));
            }

            @Test 
            void testMultipleSubtractions() throws IOException {
                Subtraction subtraction = new Subtraction(new Subtraction(v, c2), new Subtraction(c2, c1));
                assertTrue(subtraction.equals(parser.parse(subtraction.toString(), env)));
            }
        }

        @Nested
        class ErrorTests{
            
            @Test
            void testInvalidExpression() {
                assertThrows(SyntaxErrorException.class, () -> {
                    parser.parse("5 + * 3", env);
                });
            }

            @Test
            void testUnclosedParentheses() {
                assertThrows(SyntaxErrorException.class, () -> {
                    parser.parse("(5 + 3", env);
                });
            }

            @Test
            void testInvalidFunctionCall() {
                assertThrows(SyntaxErrorException.class, () -> {
                    parser.parse("sin(5, 3)", env);
                });
            }

            @Test
            void testEmptyExpression() {
                assertThrows(SyntaxErrorException.class, () -> {
                    parser.parse("", env);
                });
            }

            @Test
            void illegalAssignment() {
                assertThrows(IllegalAssignmentException.class, () -> {
                    parser.parse("x = Quit", env);
                });
            }
        }
    }
}

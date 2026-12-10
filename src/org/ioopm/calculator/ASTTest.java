package org.ioopm.calculator;
import org.ioopm.calculator.ast.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;


public class ASTTest {

    private Environment env;

    @BeforeEach
    void setUp() {
        env = new Environment();
    }

    @Nested
    class ConstantTests {
        private Constant c;

        @BeforeEach
        void setUp() {
            c = new Constant(5);
        }

        @Test
        void testGetValue() {
            assertEquals(5, c.getValue());
        }

        @Test
        void testIsConstant() {
            assertTrue(c.isConstant());
        }

        @Test
        void testGetName() {
            assertThrows(RuntimeException.class, c::getName);
        }

        @Test
        void testIsCommand() {
            assertFalse(c.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(70, c.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("5", c.toString());
            assertEquals("2.5", new Constant(2.5).toString());
            assertEquals("-5", new Constant(-5).toString());

        }

        @Test
        void testEquals() {
            assertEquals(c, new Constant(5));
            assertNotEquals(c, new Constant(1));
            assertNotEquals(c, new Variable("x"));
            assertNotEquals(c, null);
        }
        
        @Test 
        void testEval() {
            assertEquals(c, c.eval(env));
        }

    }



    @Nested
    class VariableTest {

        private Variable x;

        @BeforeEach
        void setUp() {
            x = new Variable("x");

        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, x::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(x.isConstant());

        }
        @Test
        // why is this not name?
        void testGetIdentifrier() {
            assertEquals("x", x.getidentifier());

        }

        @Test
        void testIsCommand() {
            assertFalse(x.isCommand());

        }

        @Test
        void testGetPriority() {
            assertEquals(70, x.getPriority());

        }

        @Test
        void testToString() {
            // just returns identifier
            assertEquals("x", x.toString());

        }

        @Test
        void testEquals() {
            assertEquals(x, new Variable("x"));
            assertNotEquals(x, new Variable("y"));
            assertNotEquals(x, new Constant(5));
            assertNotEquals(x, null);

        }

        @Test
        void testEval() {
            assertEquals(x, x.eval(env));
        }
    }

    @Nested
    class NamedConstantTest {

        private NamedConstant n;

        @BeforeEach
        void setUp() {
            n = new NamedConstant("n", 5);
        }

        @Test
        void testGetValue() {
            assertEquals(5, n.getValue());

        }

        @Test
        void testIsConstant() {
            assertTrue(n.isConstant());

        }
        @Test
        void testGetName() {
            assertEquals("n", n.getName());

        }

        @Test
        void testIsCommand() {
            assertFalse(n.isCommand());

        }

        @Test
        void testGetPriority() {
            assertEquals(70, n.getPriority());

        }

        @Test
        void testToString() {
            assertEquals("n", n.toString());

        }

        @Test
        void testEquals() {
            assertEquals(n, new Constant(5));
            assertNotEquals(n, new Constant(1));
            assertNotEquals(n, new Variable("x"));
            assertNotEquals(n, null);
            

        }

        @Test
        void testEval() {
            assertEquals(n, n.eval(env));
        }
    }
}

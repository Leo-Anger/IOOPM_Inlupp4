package org.ioopm.calculator.tests;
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
        void testGetIdentifier() {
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

        @Test
        void testGetName() {
            assertThrows(RuntimeException.class, x::getName);
        }

        @Test
        void testIsVariable() {
            assertTrue(x.isVariable());
        }

        @Test
        void testEvalAssigned() {
            env.put(new Variable("x"), new Constant(5));
            assertEquals(new Constant(5), x.eval(env));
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

    @Nested
    class AdditionTest {

        private Constant lhs;
        private Constant rhs;
        private Addition a;

        @BeforeEach
        void setUp() {
            lhs = new Constant(2);
            rhs = new Constant(3);
            a = new Addition(lhs, rhs);
        }

        @Test
        void testGetValue() {
           assertThrows(RuntimeException.class, a::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(a.isConstant());

        }
        @Test
        void testGetName() {
            assertEquals("+", a.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(a.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(10, a.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("2 + 3", a.toString());
        }

        @Test
        void testEquals() {
            assertEquals(a, new Addition(new Constant(2), new Constant(3)));
            assertNotEquals(a, new Addition(new Constant(1), new Constant(3)));
            assertNotEquals(a, new Addition(new Constant(2), new Constant(4)));
            assertNotEquals(a, null);
        }

        @Test
        void testEval() {
            assertEquals(new Constant(5), a.eval(env));

        }

        @Test
        void testGetLhs() {
            assertSame(lhs, a.getLhs());
        }

        @Test
        void testGetRhs() {
            assertSame(rhs, a.getRhs());
        }

        @Test
        void testEvalUnknownVariable() {
            Addition expression = new Addition(new Constant(6), new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            Addition expression = new Addition(new Constant(6), new Variable("x"));
            assertEquals(new Constant(8), expression.eval(env));
        }
    }

    @Nested
    class SubtractionTest {

        private Constant lhs;
        private Constant rhs;
        private Subtraction s;

        @BeforeEach
        void setUp() {
           lhs = new Constant(5);
           rhs = new Constant(3);
           s = new Subtraction(lhs, rhs);

        }

        @Test
        void testGetValue() {
           assertThrows(RuntimeException.class, s::getValue);

        }

        @Test
        void testIsConstant() {
            assertFalse(s.isConstant());

        }
        @Test
        void testGetName() {
            assertEquals("-", s.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(s.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(20, s.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("5 - 3", s.toString());
        }

        @Test
        void testEquals() {
            assertEquals(s, new Subtraction(new Constant(5), new Constant(3)));
            assertNotEquals(s, new Subtraction(new Constant(1), new Constant(3)));
            assertNotEquals(s, new Subtraction(new Constant(5), new Constant(4)));
            assertNotEquals(s, null);

        }

        @Test
        void testEval() {
            assertEquals(new Constant(2), s.eval(env));
        }

        @Test
        void testGetLhs() {
            assertSame(lhs, s.getLhs());
        }

        @Test
        void testGetRhs() {
            assertSame(rhs, s.getRhs());
        }

        @Test
        void testEvalUnknownVariable() {
            Subtraction expression = new Subtraction(new Constant(6), new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            Subtraction expression = new Subtraction(new Constant(6), new Variable("x"));
            assertEquals(new Constant(4), expression.eval(env));
        }
    }

    @Nested
    class MultiplicationTest {

        private Constant lhs;
        private Constant rhs;
        private Multiplication m;

        @BeforeEach
        void setUp() {
            lhs = new Constant(2);
            rhs = new Constant(3);
            m = new Multiplication(lhs, rhs);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, m::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(m.isConstant());
        }
        @Test
        void testGetName() {
            assertEquals("*", m.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(m.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(40, m.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("2 * 3", m.toString());
        }

        @Test
        void testEquals() {
            assertEquals(m, new Multiplication(new Constant(2), new Constant(3)));
            assertNotEquals(m, new Multiplication(new Constant(1), new Constant(3)));
            assertNotEquals(m, new Multiplication(new Constant(2), new Constant(4)));
            assertNotEquals(m, null);
        }

        @Test
        void testEval() {
            assertEquals(new Constant(6), m.eval(env));
        }

        @Test
        void testGetLhs() {
            assertSame(lhs, m.getLhs());
        }

        @Test
        void testGetRhs() {
            assertSame(rhs, m.getRhs());
        }

        @Test
        void testEvalUnknownVariable() {
            Multiplication expression = new Multiplication(new Constant(6), new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            Multiplication expression = new Multiplication(new Constant(6), new Variable("x"));
            assertEquals(new Constant(12), expression.eval(env));
        }

        @Test
        void testNestedToString() {
            SymbolicExpression expression = new Multiplication(
                new Addition(new Constant(2), new Constant(3)),
                new Constant(4));
            assertEquals("(2 + 3) * 4", expression.toString());
        }
    }

    @Nested
    class DivisionTest {

        private Constant lhs;
        private Constant rhs;
        private Division d;

        @BeforeEach
        void setUp() {
            lhs = new Constant(6);
            rhs = new Constant(3);
            d = new Division(lhs, rhs);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, d::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(d.isConstant());
        }
        @Test
        void testGetName() {
            assertEquals("/", d.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(d.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(40, d.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("6 / 3", d.toString());
        }

        @Test
        void testEquals() {
            assertEquals(d, new Division(new Constant(6), new Constant(3)));
            assertNotEquals(d, new Division(new Constant(1), new Constant(3)));
            assertNotEquals(d, new Division(new Constant(6), new Constant(4)));
            assertNotEquals(d, null);
        }

        @Test
        void testEval() {
            assertEquals(new Constant(2), d.eval(env));
        }

        @Test
        void testGetLhs() {
            assertSame(lhs, d.getLhs());
        }

        @Test
        void testGetRhs() {
            assertSame(rhs, d.getRhs());
        }

        @Test
        void testEvalUnknownVariable() {
            Division expression = new Division(new Constant(6), new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            Division expression = new Division(new Constant(6), new Variable("x"));
            assertEquals(new Constant(3), expression.eval(env));
        }
    }

    @Nested
    class AssignmentTest {

        private Constant lhs;
        private Variable rhs;
        private Assignment a;

        @BeforeEach
        void setUp() {
            lhs = new Constant(5);
            rhs = new Variable("x");
            a = new Assignment(lhs, rhs);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, a::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(a.isConstant());
            assertFalse(rhs.isConstant());
        }

        @Test
        void testGetName() {
            assertEquals("=", a.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(a.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(-10, a.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("5 = x", a.toString());
        }

        @Test
        void testEquals() {
            assertEquals(a, new Assignment(new Constant(5), new Variable("x")));
            assertNotEquals(a, new Assignment(new Constant(1), new Variable("x")));
            assertNotEquals(a, new Assignment(new Constant(5), new Variable("y")));
            assertNotEquals(a, null);
        }

        @Test
        void testEval() {
            assertEquals(new Constant(5), a.eval(env));
            assertEquals(new Constant(5), env.get(rhs));
            assertEquals(5.0, rhs.eval(env).getValue());
        }

        @Test
        void testGetLhs() {
            assertSame(lhs, a.getLhs());
        }

        @Test
        void testGetRhs() {
            assertSame(rhs, a.getRhs());
        }

        @Test
        void testIllegalAssignment() {
            Assignment invalid = new Assignment(lhs, new Constant(2));
            assertThrows(IllegalAssignmentException.class, () -> invalid.eval(env));
            assertTrue(env.isEmpty());
        }

        @Test
        void testReassignment() {
            a.eval(env);
            new Assignment(new Constant(10), rhs).eval(env);
            assertEquals(new Constant(10), env.get(rhs));
        }

        @Test
        void testExpressionAssignment() {
            Assignment expression = new Assignment(
                new Addition(new Constant(2), new Constant(3)), rhs);
            assertEquals(new Constant(5), expression.eval(env));
            assertEquals(new Constant(5), env.get(rhs));
        }
    }

    @Nested
    class NegationTest {
        private Constant param;
        private Negation u;

        @BeforeEach
        void setUp() {
            param = new Constant(5);
            u = new Negation(param);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, u::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(u.isConstant());
        }

        @Test
        void testGetName() {
            assertEquals("Neg", u.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(u.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(0, u.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("-5", u.toString());
        }

        @Test
        void testEquals() {
            assertEquals(u, new Negation(new Constant(5)));
            assertNotEquals(u, new Negation(new Constant(3)));
            assertNotEquals(u, new Sin(param));
            assertNotEquals(u, null);
        }

        @Test
        void testEval() {
            SymbolicExpression result = u.eval(env);
            assertTrue(result.isConstant());
            assertEquals(-5.0, result.getValue(), 1e-9);
        }

        @Test
        void testGetParam() {
            assertSame(param, u.getParam());
        }

        @Test
        void testEvalUnknownVariable() {
            Negation expression = new Negation(new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            SymbolicExpression expression = new Negation(new Variable("x"));
            assertEquals(-2.0, expression.eval(env).getValue(), 1e-9);
        }

        @Test
        void testSymbolicToString() {
            assertEquals("-(x)", new Negation(new Variable("x")).toString());
        }
    }

    @Nested
    class SinTest {
        private Constant param;
        private Sin u;

        @BeforeEach
        void setUp() {
            param = new Constant(Math.PI / 2);
            u = new Sin(param);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, u::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(u.isConstant());
        }

        @Test
        void testGetName() {
            assertEquals("Sin", u.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(u.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(60, u.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("Sin(2)", new Sin(new Constant(2)).toString());
        }

        @Test
        void testEquals() {
            assertEquals(u, new Sin(new Constant(Math.PI / 2)));
            assertNotEquals(u, new Sin(new Constant(3)));
            assertNotEquals(u, new Cos(param));
            assertNotEquals(u, null);
        }

        @Test
        void testEval() {
            SymbolicExpression result = u.eval(env);
            assertTrue(result.isConstant());
            assertEquals(1.0, result.getValue(), 1e-9);
        }

        @Test
        void testGetParam() {
            assertSame(param, u.getParam());
        }

        @Test
        void testEvalUnknownVariable() {
            Sin expression = new Sin(new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            SymbolicExpression expression = new Sin(new Variable("x"));
            assertEquals(Math.sin(2.0), expression.eval(env).getValue(), 1e-9);
        }
    }

    @Nested
    class CosTest {
        private Constant param;
        private Cos u;

        @BeforeEach
        void setUp() {
            param = new Constant(0);
            u = new Cos(param);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, u::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(u.isConstant());
        }

        @Test
        void testGetName() {
            assertEquals("Cos", u.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(u.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(60, u.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("Cos(0)", u.toString());
        }

        @Test
        void testEquals() {
            assertEquals(u, new Cos(new Constant(0)));
            assertNotEquals(u, new Cos(new Constant(3)));
            assertNotEquals(u, new Sin(param));
            assertNotEquals(u, null);
        }

        @Test
        void testEval() {
            SymbolicExpression result = u.eval(env);
            assertTrue(result.isConstant());
            assertEquals(1.0, result.getValue(), 1e-9);
        }

        @Test
        void testGetParam() {
            assertSame(param, u.getParam());
        }

        @Test
        void testEvalUnknownVariable() {
            Cos expression = new Cos(new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            SymbolicExpression expression = new Cos(new Variable("x"));
            assertEquals(Math.cos(2.0), expression.eval(env).getValue(), 1e-9);
        }
    }

    @Nested
    class ExpTest {
        private Constant param;
        private Exp u;

        @BeforeEach
        void setUp() {
            param = new Constant(0);
            u = new Exp(param);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, u::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(u.isConstant());
        }

        @Test
        void testGetName() {
            assertEquals("Exp", u.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(u.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(60, u.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("Exp(0)", u.toString());
        }

        @Test
        void testEquals() {
            assertEquals(u, new Exp(new Constant(0)));
            assertNotEquals(u, new Exp(new Constant(3)));
            assertNotEquals(u, new Log(param));
            assertNotEquals(u, null);
        }

        @Test
        void testEval() {
            SymbolicExpression result = u.eval(env);
            assertTrue(result.isConstant());
            assertEquals(1.0, result.getValue(), 1e-9);
        }

        @Test
        void testGetParam() {
            assertSame(param, u.getParam());
        }

        @Test
        void testEvalUnknownVariable() {
            Exp expression = new Exp(new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            SymbolicExpression expression = new Exp(new Variable("x"));
            assertEquals(Math.exp(2.0), expression.eval(env).getValue(), 1e-9);
        }
    }

    @Nested
    class LogTest {
        private Constant param;
        private Log u;

        @BeforeEach
        void setUp() {
            param = new Constant(1);
            u = new Log(param);
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, u::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(u.isConstant());
        }

        @Test
        void testGetName() {
            assertEquals("Log", u.getName());
        }

        @Test
        void testIsCommand() {
            assertFalse(u.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(60, u.getPriority());
        }

        @Test
        void testToString() {
            assertEquals("Log(1)", u.toString());
        }

        @Test
        void testEquals() {
            assertEquals(u, new Log(new Constant(1)));
            assertNotEquals(u, new Log(new Constant(3)));
            assertNotEquals(u, new Exp(param));
            assertNotEquals(u, null);
        }

        @Test
        void testEval() {
            SymbolicExpression result = u.eval(env);
            assertTrue(result.isConstant());
            assertEquals(0.0, result.getValue(), 1e-9);
        }

        @Test
        void testGetParam() {
            assertSame(param, u.getParam());
        }

        @Test
        void testEvalUnknownVariable() {
            Log expression = new Log(new Variable("x"));
            assertEquals(expression, expression.eval(env));
        }

        @Test
        void testEvalKnownVariable() {
            env.put(new Variable("x"), new Constant(2));
            SymbolicExpression expression = new Log(new Variable("x"));
            assertEquals(Math.log(2.0), expression.eval(env).getValue(), 1e-9);
        }
    }

    @Nested
    class QuitTest {
        private Quit c;

        @BeforeEach
        void setUp() {
            c = Quit.instance();
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, c::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(c.isConstant());
        }

        @Test
        void testGetName() {
            assertThrows(RuntimeException.class, c::getName);
        }

        @Test
        void testIsCommand() {
            assertTrue(c.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(0, c.getPriority());
        }

        @Test
        void testToString() {
            // Current implementation inherits Object.toString().
            // Revisit if Ticket 1 Step 2 requires command text instead.
            assertEquals(c.getClass().getName() + "@"
                + Integer.toHexString(c.hashCode()), c.toString());
        }

        @Test
        void testEquals() {
            assertEquals(c, Quit.instance());
            assertNotEquals(c, Vars.instance());
            assertNotEquals(c, null);
        }

        @Test
        void testEval() {
            assertThrows(RuntimeException.class, () -> c.eval(env));
        }

        @Test
        void testSingleton() {
            assertSame(c, Quit.instance());
        }
    }

    @Nested
    class VarsTest {
        private Vars c;

        @BeforeEach
        void setUp() {
            c = Vars.instance();
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, c::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(c.isConstant());
        }

        @Test
        void testGetName() {
            assertThrows(RuntimeException.class, c::getName);
        }

        @Test
        void testIsCommand() {
            assertTrue(c.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(0, c.getPriority());
        }

        @Test
        void testToString() {
            // Current implementation inherits Object.toString().
            // Revisit if Ticket 1 Step 2 requires command text instead.
            assertEquals(c.getClass().getName() + "@"
                + Integer.toHexString(c.hashCode()), c.toString());
        }

        @Test
        void testEquals() {
            assertEquals(c, Vars.instance());
            assertNotEquals(c, Clear.instance());
            assertNotEquals(c, null);
        }

        @Test
        void testEval() {
            assertThrows(RuntimeException.class, () -> c.eval(env));
        }

        @Test
        void testSingleton() {
            assertSame(c, Vars.instance());
        }
    }

    @Nested
    class ClearTest {
        private Clear c;

        @BeforeEach
        void setUp() {
            c = Clear.instance();
        }

        @Test
        void testGetValue() {
            assertThrows(RuntimeException.class, c::getValue);
        }

        @Test
        void testIsConstant() {
            assertFalse(c.isConstant());
        }

        @Test
        void testGetName() {
            assertThrows(RuntimeException.class, c::getName);
        }

        @Test
        void testIsCommand() {
            assertTrue(c.isCommand());
        }

        @Test
        void testGetPriority() {
            assertEquals(0, c.getPriority());
        }

        @Test
        void testToString() {
            // Current implementation inherits Object.toString().
            // Revisit if Ticket 1 Step 2 requires command text instead.
            assertEquals(c.getClass().getName() + "@"
                + Integer.toHexString(c.hashCode()), c.toString());
        }

        @Test
        void testEquals() {
            assertEquals(c, Clear.instance());
            assertNotEquals(c, Quit.instance());
            assertNotEquals(c, null);
        }

        @Test
        void testEval() {
            assertThrows(RuntimeException.class, () -> c.eval(env));
        }

        @Test
        void testSingleton() {
            assertSame(c, Clear.instance());
        }
    }

}

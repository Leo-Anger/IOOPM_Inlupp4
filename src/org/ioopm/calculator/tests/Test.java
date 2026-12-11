package org.ioopm.calculator.tests;
import org.ioopm.calculator.ast.*;


class Test {
    static public void testPrinting(String expected, SymbolicExpression e) {
        if (expected.equals("" + e)) {
            System.out.println("Printing Passed: " + e);
        } else {
            System.out.println("Printing Error: expected '" + expected + "' but got '" + e + "'");
        }
    }

    public static void testEvaluating(SymbolicExpression expected, SymbolicExpression e, Environment vars) {
        SymbolicExpression r = e.eval(vars);
        if (r.equals(expected)) {
            System.out.println("Eval Passed: " + e);
        } else {
            System.out.println("Eval Error: expected '" + expected + "' but got '" + r + "'");
        }
    }
    public static void main(String[] args) {
        Environment vars = new Environment();
        Constant c1 = new Constant(5);
        Constant c2 = new Constant(2);
        Variable v = new Variable("x");
        Addition a = new Addition(c1, v);
        Multiplication m = new Multiplication(a, c2);
        Sin s = new Sin(m);
        Subtraction sub = new Subtraction(s, c2);
        Log log = new Log(sub);
        Exp exp = new Exp(c2);
        Negation neg = new Negation(c1);
        Addition nadd = new Addition(c2, neg);
        Negation n2 = new Negation(new Addition(c1, c2));

        assert a.getName().equals("+");
        
        testPrinting("5", c1);

        testPrinting("(5 + x) * 2", m);

        testPrinting("Sin((5 + x) * 2) - 2", sub);

        testPrinting("Log(Sin((5 + x) * 2) - 2)", log);

        testPrinting("Exp(2)", exp);

        testPrinting("-5", neg);

        testPrinting("2 + (-5)", nadd);

        testPrinting("-(5 + 2)", n2);
        //Quit quit = new Quit();
        //Multiplication multanswer = new Multiplication(c2, v);
        //Addition addanswer = new Addition(new Constant(10), multanswer);
        //testEvaluating(addanswer, m, vars);

        testEvaluating(new Constant(15.0), new Addition(c1, new Multiplication(c2, c1)), vars);
        //testEvaluating(new Addition(c1, new Multiplication(c2, c1)), new Constant(15), vars);

        //testEvaluating(new Multiplication(new Constant(20), new Variable("y")), new Multiplication(c1, new Multiplication(new Variable("y"), new Constant(4))), vars);

        Variable b = new Variable("b");
        //Variable c = new Variable("b");
        //System.out.println("c = " + c.hashCode() + "\nb = " + b.hashCode());

        Assignment ass = new Assignment(new Multiplication(c1, c2), b);
        SymbolicExpression test = ass.eval(vars);

        testEvaluating(new Constant(20), new Multiplication(test, c2), vars);
        testEvaluating(new Constant(20), new Multiplication(ass, c2), new Environment());
        NamedConstant gravity = new NamedConstant("g", 9.82);
        testEvaluating(new Constant(14.82), new Addition(gravity, c1), vars);
        Assignment illegalAss = new Assignment(c2, gravity);
        // illegalAss.eval(vars);
    }
}
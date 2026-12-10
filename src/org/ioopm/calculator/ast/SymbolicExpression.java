package org.ioopm.calculator.ast;
import java.util.HashMap;

public abstract class SymbolicExpression {
    private String name; 
    private String[] subExpressions;
    private int priority;
    
    /// The second argument allows us to pass in 0 or more arguments
    public SymbolicExpression(String name, Object... subExpressions) {
        this.name = name;
        this.subExpressions = new String[subExpressions.length];
        for (int i = 0; i < subExpressions.length; ++i) {
            this.subExpressions[i] = subExpressions[i].toString();
        }
    }
    
    public boolean isConstant() {
        return false;
    }

    public boolean isVariable() {
        return false;
    }

    public boolean isCommand() {
        return false;
    }

    public String getName() {
        throw new RuntimeException("getName() called on expression with no operator");
    }

    public int getPriority() {
        return this.priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getValue() {
        throw new RuntimeException("Expression is not a constant");
    }

    /**
     * Evaluates the given SymbolicExpression, returning a simplified AST.
     * @return a simplified SymbolicExpression to be interpreted by the main loop.
     * @throws IllegalAssignmentException If assignment operations is attempted to a non-variable.
     */
    public abstract SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars);
}

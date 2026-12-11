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

    public boolean isNamedConstant() {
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

    public SymbolicExpression accept(Visitor v) {
        throw new RuntimeException("accept() called on expression with no operator");
    }
}

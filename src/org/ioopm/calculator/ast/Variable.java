package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Variable extends Atom{
    private String identifier;
    
    public Variable(String identifier) {
        super("Variable");
        this.identifier = identifier;
    }

    public String getidentifier() {
        return identifier;
    }

    @Override
    public boolean isVariable() {
        return true;
    }

    public String toString() {
        return getidentifier();
    }

    public boolean equals(Object other) {
        if (other instanceof Variable) {
            return this.equals((Variable) other);
        } else {
            return false;
        }
    }

    public boolean equals(Variable other) {
        /// access a private field of other
        
        return this.identifier.equals(other.identifier);
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        if (vars.containsKey(this)) {
            SymbolicExpression arg = vars.get(this);
            if (arg.isConstant()){
                return new Constant(arg.getValue());
            }
            return arg;
        } 
        return new Variable(identifier);
    }

    public int hashCode() {
        return identifier.hashCode();
    }
}

package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Variable extends Atom implements Comparable<Variable>{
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

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }

    @Override
    public int compareTo(Variable other) {
        return this.identifier.compareTo(other.identifier);
    }

    public int hashCode() {
        return identifier.hashCode();
    }
}

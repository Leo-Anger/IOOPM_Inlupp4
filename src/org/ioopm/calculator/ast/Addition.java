package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Addition extends Binary{
    
    //public Addition() {
    //    super("Addition", lhs, rhs);
    //}

    public Addition(SymbolicExpression lhs, SymbolicExpression rhs) {
        super("+", lhs, rhs);
        this.setPriority(10);
    }

    @Override
    public String getName() {
        return "+";
    }
    
    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }

    @Override
    public boolean equals(Binary other) {
        /// access a private field of other
        boolean nameEqual = this.getName().equals(other.getName());
        boolean rhsEqual = getRhs().equals(other.getRhs());
        boolean lhsEqual;
        if (rhsEqual == false) {
            rhsEqual = getRhs().equals(other.getLhs());
            lhsEqual = getLhs().equals(other.getRhs());
        }
        else {
            lhsEqual = getLhs().equals(other.getLhs());
        }
        
        return nameEqual && rhsEqual && lhsEqual;
    }
}

package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Multiplication extends Binary{
    
    public Multiplication(SymbolicExpression lhs, SymbolicExpression rhs) {
        super("*", lhs, rhs);
        this.setPriority(40);
    }

    @Override
    public String getName() {
        return "*";
    }

    @Override
    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        SymbolicExpression arg1 = getLhs().eval(vars);
        SymbolicExpression arg2 = getRhs().eval(vars);
        if (arg1.isConstant() && arg2.isConstant()) {
            return new Constant(arg1.getValue() * arg2.getValue());
        } else {
            return new Multiplication(arg1, arg2);
        }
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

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
}

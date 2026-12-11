package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Cos extends Unary{
    
    public Cos(SymbolicExpression param) {
        super("Cos", param);
    }

    @Override
    public String getName() {
        return "Cos";
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }

}

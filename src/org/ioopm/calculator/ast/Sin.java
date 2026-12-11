package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Sin extends Unary{
    
    public Sin(SymbolicExpression param) {
        super("Sin", param);
    }

    @Override
    public String getName() {
        return "Sin";
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }
}

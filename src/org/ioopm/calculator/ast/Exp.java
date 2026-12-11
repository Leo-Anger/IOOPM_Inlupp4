package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Exp extends Unary{
    
    public Exp(SymbolicExpression param) {
        super("Exp", param);
    }

    @Override
    public String getName() {
        return "Exp";
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }
}

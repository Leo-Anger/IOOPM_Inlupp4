package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Log extends Unary{

    
    public Log(SymbolicExpression param) {
        super("Log", param);
    }

    @Override
    public String getName() {
        return "Log";
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }
}

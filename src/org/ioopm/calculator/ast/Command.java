package org.ioopm.calculator.ast;
import java.util.HashMap;

public abstract class Command extends SymbolicExpression{
    public Command(String name){
        super(name);
    }

    public boolean isCommand() {
        return true;
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        throw new RuntimeException("Cannot evaluate a command");
    }
}

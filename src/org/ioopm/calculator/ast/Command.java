package org.ioopm.calculator.ast;
import java.util.HashMap;

public abstract class Command extends SymbolicExpression{
    public Command(String name){
        super(name);
    }

    @Override
    public boolean isCommand() {
        return true;
    }
}

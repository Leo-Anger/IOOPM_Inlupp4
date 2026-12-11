package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Clear extends Command {
    private static final Clear theInstance = new Clear();
    private Clear() {
        super("Clear");
    }
    
    public static Clear instance() {
        return theInstance;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        throw new RuntimeException("accept() called on a command");
    }

}
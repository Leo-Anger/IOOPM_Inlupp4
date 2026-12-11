package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Quit extends Command {
    private static final Quit theInstance = new Quit();
    private Quit() {
        super("Quit");
    }
    
    public static Quit instance() {
        return theInstance;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        throw new RuntimeException("accept() called on a command");
    }

}

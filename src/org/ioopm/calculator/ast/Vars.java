package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Vars extends Command {
    private static final Vars theInstance = new Vars();
    private Vars() {
        super("Vars");
    }

    public static Vars instance() {
        return theInstance;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        throw new RuntimeException("accept() called on a command");
    }

}
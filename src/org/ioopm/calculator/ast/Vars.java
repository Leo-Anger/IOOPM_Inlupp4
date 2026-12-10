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
}
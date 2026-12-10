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

}
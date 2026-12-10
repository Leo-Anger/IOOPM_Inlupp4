package org.ioopm.calculator.ast;

public abstract class Atom extends SymbolicExpression{
    public Atom(String name) {
        super(name);
        this.setPriority(70);
    }
}

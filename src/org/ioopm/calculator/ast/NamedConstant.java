package org.ioopm.calculator.ast;
import java.util.HashMap;

public class NamedConstant extends Constant {
    private String name;

    public NamedConstant(String name, double value) {
    /// Does it need to call super?
        super(value);
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public boolean isNamedConstant() {
        return true;
    }
}

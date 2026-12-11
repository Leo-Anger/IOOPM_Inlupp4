package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Constant extends Atom{
    private double value;

    public Constant(double value) {
    /// Does it need to call super?
        super("Constant");
        this.value = value;
    }
    
    @Override
    public boolean isConstant() {
        return true;
    }

    @Override
    public double getValue() {
        return value;
    }

    public String toString() {
        String s = String.valueOf(this.value);
        s = s.contains(".") ? s.replaceAll("0*$","").replaceAll("\\.$","") : s; // credit to: Kent on stack overflow
        return s;
    }

    public boolean equals(Object other) {
        if (other instanceof Constant) {
            return equals((Constant) other);
        } else {
            return false;
        }
    }

    public boolean equals(Constant other) {
        /// access a private field of other
        return this.value == other.value;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }

    public int hashCode() {
        return String.valueOf(value).hashCode();
    }
}

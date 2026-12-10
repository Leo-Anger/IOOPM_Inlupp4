package org.ioopm.calculator.ast;

public abstract class Unary extends SymbolicExpression{
    private SymbolicExpression param;

    public Unary(String name, SymbolicExpression param) {
        super(name);
        this.param = param;
        this.setPriority(60);
    }

    public SymbolicExpression getParam() {
        return param;
    }

    public String toString() {
    /// Note how the call to toString() is not necessary
        return this.getName() + "(" + this.param.toString() + ")";
    }

    public boolean equals(Object other) {
        if (other instanceof Unary) {
            return this.equals((Unary) other);
        } else {
            return false;
        }
    }

    public boolean equals(Unary other) {
        /// access a private field of other
        boolean nameCheck = this.getName() == other.getName();
        boolean paramCheck = this.param.equals(other.param);
        return nameCheck && paramCheck;
    }
}

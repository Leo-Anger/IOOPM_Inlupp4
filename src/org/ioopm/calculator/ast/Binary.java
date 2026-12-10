package org.ioopm.calculator.ast;

public abstract class Binary extends SymbolicExpression{
    private SymbolicExpression lhs;
    private SymbolicExpression rhs;

    public Binary(String name, SymbolicExpression lhs, SymbolicExpression rhs) {
        super(name);
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public SymbolicExpression getLhs() {
        return lhs;
    }

    public SymbolicExpression getRhs() {
        return rhs;
    }

    public String toString() {
        
        if(getPriority() > lhs.getPriority() && getPriority() <= rhs.getPriority()){
            return"("+ this.lhs.toString() + ") " + this.getName() + " " + this.rhs.toString();
        }

        if(getPriority() <= lhs.getPriority() && getPriority() > rhs.getPriority()){
            return this.lhs.toString() + " " + this.getName() + " (" + this.rhs.toString() + ")";
        }

        if(getPriority() > lhs.getPriority() && getPriority() > rhs.getPriority()){
            return"("+ this.lhs.toString() + ") " + this.getName() + " (" + this.rhs.toString() + ")";
        }
        
    return this.lhs.toString() + " " + this.getName() + " " + this.rhs.toString();
    }

    public boolean equals(Object other) {
        if (other instanceof Binary) {
            return this.equals((Binary) other);
        } else {
            return false;
        }
    }

    public boolean equals(Binary other) {
        /// access a private field of other
        boolean nameEqual = this.getName().equals(other.getName());
        boolean rhsEqual = rhs.equals(other.rhs);
        boolean lhsEqual = lhs.equals(other.lhs);
        
        return nameEqual && rhsEqual && lhsEqual;
    }
}

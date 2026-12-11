package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Subtraction extends Binary {
    
    public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs) {
        super("-", lhs, rhs);
        this.setPriority(20);
    }

    @Override
    public String getName() {
        return "-";
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }
    
    public String toString() {
        
        
        if(getPriority() > getLhs().getPriority() && getPriority() <= getRhs().getPriority()){
            return"("+ this.getLhs().toString() + ") " + this.getName() + " " + this.getRhs().toString();
        }

        if(getPriority() <= getLhs().getPriority() && getPriority() > getRhs().getPriority()){
            return this.getLhs().toString() + " " + this.getName() + " (" + this.getRhs().toString() + ")";
        }

        if(getPriority() > getLhs().getPriority() && getPriority() > getRhs().getPriority()){
            return"("+ this.getLhs().toString() + ") " + this.getName() + " (" + this.getRhs().toString() + ")";
        }
        
        if (this.getRhs() instanceof Subtraction) { //|| this.getRhs() instanceof Addition) {
            return this.getLhs().toString() + " " + this.getName() + " (" + this.getRhs().toString()+ ")";
        }
        
        return this.getLhs().toString() + " " + this.getName() + " " + this.getRhs().toString();

        
    }
}

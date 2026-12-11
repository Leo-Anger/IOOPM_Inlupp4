package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Division extends Binary{
    
    public Division(SymbolicExpression lhs, SymbolicExpression rhs) {
        super("/", lhs, rhs);
        this.setPriority(40);
    }

    @Override
    public String getName() {
        return "/";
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
        
        if (this.getRhs() instanceof Division) {
            return this.getLhs().toString() + " " + this.getName() + " (" + this.getRhs().toString()+ ")";
        }
        
        return this.getLhs().toString() + " " + this.getName() + " " + this.getRhs().toString();

        
    }
}

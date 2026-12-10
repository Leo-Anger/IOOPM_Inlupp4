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

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        SymbolicExpression arg1 = getLhs().eval(vars);
        SymbolicExpression arg2 = getRhs().eval(vars);
        if (arg1.isConstant() && arg2.isConstant()) {
            return new Constant(arg1.getValue() / arg2.getValue());
        } else {
            return new Division(arg1, arg2);
        }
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

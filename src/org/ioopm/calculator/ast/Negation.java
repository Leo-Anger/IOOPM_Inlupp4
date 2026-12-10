package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Negation extends Unary{
    
    public Negation(SymbolicExpression param) {
        super("Neg", param);
        this.setPriority(0);
    }

    @Override
    public String getName() {
        return "Neg";
    }

    public String toString() {
        if (getParam().isConstant()){
            return "-" + getParam().toString();
        }
        return "-(" + getParam().toString() + ")";
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        SymbolicExpression arg = this.getParam().eval(vars);
        if (arg.isConstant()) {
            return new Constant((arg).getValue() * -1);
        } else {
            return new Negation(arg);
        }
    }
}

package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Cos extends Unary{
    
    public Cos(SymbolicExpression param) {
        super("Cos", param);
    }

    @Override
    public String getName() {
        return "Cos";
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        SymbolicExpression arg = this.getParam().eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.cos((arg).getValue()));
        } else {
            return new Cos(arg);
        }
    }

}

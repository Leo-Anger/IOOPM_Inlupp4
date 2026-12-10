package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Exp extends Unary{
    
    public Exp(SymbolicExpression param) {
        super("Exp", param);
    }

    @Override
    public String getName() {
        return "Exp";
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        SymbolicExpression arg = this.getParam().eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.exp(arg.getValue()));
        } else {
            return new Exp(arg);
        }
    }
}

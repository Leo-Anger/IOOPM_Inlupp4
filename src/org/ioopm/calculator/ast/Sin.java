package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Sin extends Unary{
    
    public Sin(SymbolicExpression param) {
        super("Sin", param);
    }

    @Override
    public String getName() {
        return "Sin";
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        SymbolicExpression arg = this.getParam().eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.sin((arg).getValue()));
        } else {
            return new Sin(arg);
        }
    }
}

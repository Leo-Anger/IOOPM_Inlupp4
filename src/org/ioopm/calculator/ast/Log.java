package org.ioopm.calculator.ast;
import java.util.HashMap;

public class Log extends Unary{

    
    public Log(SymbolicExpression param) {
        super("Log", param);
    }

    @Override
    public String getName() {
        return "Log";
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        SymbolicExpression arg = this.getParam().eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.log((arg).getValue()));
        } else {
            return new Log(arg);
        }
    }
}

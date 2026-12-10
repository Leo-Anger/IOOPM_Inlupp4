package org.ioopm.calculator.ast;
import java.util.HashMap;
import org.ioopm.calculator.ast.IllegalAssignmentException;

public class Assignment extends Binary{

    public Assignment(SymbolicExpression lhs, SymbolicExpression rhs) {
        super("Assignment", lhs, rhs);
        this.setPriority(-10);
    }

    @Override
    public String getName() {
        return "=";
    }

    public SymbolicExpression eval(HashMap<Variable, SymbolicExpression> vars) {
        if (!getRhs().isVariable()) {
            throw new IllegalAssignmentException("Cannot assign a value to non-variables");
        }
        SymbolicExpression arg1 = getLhs().eval(vars);
        vars.put((Variable)getRhs(), arg1);
        return arg1;
    }
}

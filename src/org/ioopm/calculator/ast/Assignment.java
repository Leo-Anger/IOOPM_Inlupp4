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

    @Override
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }
}

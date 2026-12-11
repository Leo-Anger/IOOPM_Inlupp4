package org.ioopm.calculator.ast;

import java.util.ArrayList;

public class ReassignmentChecker implements Visitor {
    private ArrayList<String> variables = new ArrayList<>();
    private boolean foundReassignment = false;


    public boolean check(SymbolicExpression topLevel){
        variables.clear();
        foundReassignment = false;
        topLevel.accept(this);
        return !foundReassignment;
    }

    public SymbolicExpression visit(Assignment a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        if (a.getRhs().isVariable()) {
            if (variables.contains(a.getRhs().toString())) {
                foundReassignment = true;
            } else {
                variables.add(a.getRhs().toString());
            }
        }
        return null;
    }

    public SymbolicExpression visit(Addition a){
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Clear a){
        return null;
    }

    public SymbolicExpression visit(Constant a){
        return null;
    }

    public SymbolicExpression visit(Cos a){
        a.getParam().accept(this);
        return null;
    }
    
    public SymbolicExpression visit(Division a){
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Exp a){
        a.getParam().accept(this);
        return null;
    }

    public SymbolicExpression visit(Log a){
        a.getParam().accept(this);
        return null;
    }
    
    public SymbolicExpression visit(Multiplication a){
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Negation a){
        a.getParam().accept(this);
        return null;
    }

    public SymbolicExpression visit(Quit a){
        return null;
    }

    public SymbolicExpression visit(Sin a){
        a.getParam().accept(this);
        return null;
    }

    public SymbolicExpression visit(Subtraction a){
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Variable a){
        return null;
    }
    
    public SymbolicExpression visit(Vars a){
        return null;
    }
}
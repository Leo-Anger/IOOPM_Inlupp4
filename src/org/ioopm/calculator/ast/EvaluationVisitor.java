package org.ioopm.calculator.ast;

public class EvaluationVisitor implements Visitor {
    private Environment env = null;

    public SymbolicExpression evaluate(SymbolicExpression topLevel, Environment env) {
        this.env = env;
        return topLevel.accept(this);
    }

    // This method gets called from Addition.accept(Visitor v) -- you should
    // be able to see from the eval() methods how these should behave (i.e., 
    // compare this method with your Addition::eval() and Symbolic.addition) 
    public SymbolicExpression visit(Addition n) {
        // Visit the left hand side and right hand side subexpressions
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);
        // When we come back here, the visitor has visited all subexpressions, 
        // meaning left and right point to newly created trees reduced to 
        // the extent possible (best case -- both are constants)

        // If subexpressions are fully evaluated, replace them in
        // the tree with a constant whose value is the sub of the
        // subexpressions, if not, simply construct a new addition
        // node from the new subexpressions
        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() + right.getValue());
        } else {
            return new Addition(left, right);
        }
    }
    @Override
    public SymbolicExpression visit(Subtraction n) {
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() - right.getValue());
        } else {
            return new Subtraction(left, right);
        }
    }

    @Override
    public SymbolicExpression visit(Multiplication n) {
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() * right.getValue());
        } else {
            return new Multiplication(left, right);
        }
    }

    @Override
    public SymbolicExpression visit(Division n) {
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() / right.getValue());
        } else {
            return new Division(left, right);
        }
    }

    @Override
    public SymbolicExpression visit(Assignment n) {
        if (!n.getRhs().isVariable()) {
            throw new IllegalAssignmentException(
                "Cannot assign a value to non-variables"
            );
        }

        SymbolicExpression left = n.getLhs().accept(this);

        env.put((Variable) n.getRhs(), left);

        return left;
    }

    @Override
    public SymbolicExpression visit(Negation n) {
    SymbolicExpression param = n.getParam().accept(this);

    if (param.isConstant()) {
        return new Constant(-param.getValue());
    } else {
        return new Negation(param);
    }
}

@Override
public SymbolicExpression visit(Sin n) {
    SymbolicExpression param = n.getParam().accept(this);

    if (param.isConstant()) {
        return new Constant(Math.sin(param.getValue()));
    } else {
        return new Sin(param);
    }
}

@Override
public SymbolicExpression visit(Cos n) {
    SymbolicExpression param = n.getParam().accept(this);

    if (param.isConstant()) {
        return new Constant(Math.cos(param.getValue()));
    } else {
        return new Cos(param);
    }
}

@Override
public SymbolicExpression visit(Exp n) {
    SymbolicExpression param = n.getParam().accept(this);

    if (param.isConstant()) {
        return new Constant(Math.exp(param.getValue()));
    } else {
        return new Exp(param);
    }
}

@Override
public SymbolicExpression visit(Log n) {
    SymbolicExpression param = n.getParam().accept(this);

    if (param.isConstant()) {
        return new Constant(Math.log(param.getValue()));
    } else {
        return new Log(param);
    }
}

@Override
public SymbolicExpression visit(Constant n) {
    return new Constant(n.getValue());
}

@Override
public SymbolicExpression visit(Variable n) {
    if (env.containsKey(n)) {
        SymbolicExpression arg = env.get(n);

        if (arg.isConstant()) {
            return new Constant(arg.getValue());
        }

        return arg;
    }

    return new Variable(n.getidentifier());
}

@Override
public SymbolicExpression visit(Quit n) {
    throw new RuntimeException("Cannot evaluate a command");
}

@Override
public SymbolicExpression visit(Vars n) {
    throw new RuntimeException("Cannot evaluate a command");
}

@Override
public SymbolicExpression visit(Clear n) {
    throw new RuntimeException("Cannot evaluate a command");
}

    
}
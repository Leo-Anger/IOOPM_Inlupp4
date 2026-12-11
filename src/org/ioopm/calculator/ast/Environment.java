package org.ioopm.calculator.ast;
import java.util.HashMap;
import java.util.TreeSet;

public class Environment extends HashMap<Variable, SymbolicExpression> {

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Variables: ");
        TreeSet<Variable> vars = new TreeSet<>(this.keySet());
        int size = vars.size();
        int count = 0;
        for (Variable v : vars) {
            sb.append(v.getName());
            sb.append(" = ");
            sb.append(this.get(v));
            count++;
            if (count != size) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}

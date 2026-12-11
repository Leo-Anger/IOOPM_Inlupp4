package org.ioopm.calculator;

import org.ioopm.calculator.parser.*;
import org.ioopm.calculator.ast.*;
import java.io.IOException;
import java.util.Scanner;
/// File: ParserDriver.java

class Calculator {
    public static void main(String[] args) {
        int totalEvals = 0;
        int totalSuccessfulEvals = 0;
        //double ans;
        System.err.println("WAZZZUP my homie, this is the calc speaking!");
        final CalculatorParser cp = new CalculatorParser();
        final Environment vars = new Environment();
        Environment varsBackup = new Environment();
        Scanner sc = new Scanner(System.in);
        while (true) {
            overrideHashMap(varsBackup, vars);
            System.out.print("? ");
            String input = sc.nextLine();
            SymbolicExpression next;
            try {
                next = cp.parse(input, vars);
            } catch(IOException e) {
                System.out.println(e.getMessage());
                continue;
            } catch(SyntaxErrorException e) {
                System.out.println(e.getMessage());
                continue;
            } catch(IllegalAssignmentException e) {
                System.out.println(e.getMessage());
                continue;
            }
            //#region if next.isCommand()
            if (next.isCommand()){
                if(next == Quit.instance()){
                    break;
                }
                if(next == Vars.instance()){
                    int size = vars.size();
                    int counter = 0;
                    System.out.print("{");
                    for (var entry : vars.entrySet()) {
                        counter++;
                        if (size <= counter){
                            System.out.print(entry.getKey() + "=" + entry.getValue());
                        }
                        else {
                            System.out.print(entry.getKey() + "=" + entry.getValue() + ", ");
                        }
                    }
                    System.out.print("}");
                }
                if(next == Clear.instance()){
                    System.out.print("Environment cleared!");
                    vars.clear();
                }
            }
            //#endregion
            else {
                    NamedConstantChecker namedChecker = new NamedConstantChecker();
                    ReassignmentChecker reassignChecker = new ReassignmentChecker();
                    EvaluationVisitor evaluator = new EvaluationVisitor();
                    
                    SymbolicExpression ans;
                    if(namedChecker.check(next)){
                        if(reassignChecker.check(next)){
                            ans = evaluator.evaluate(next, vars);

                            vars.put(new Variable("ans"), ans);
                            System.out.println("$$$: " + ans);
                            totalEvals++;
                            if (ans.isConstant()){
                                totalSuccessfulEvals++;
                            }
                        }
                        else {
                            System.out.println("Can't reassign variables mid-expression:");
                            overrideHashMap(vars, varsBackup);
                        }

                    }
                    else {
                        System.out.println("Can't assign value to named constants!");

                        for (Assignment a : namedChecker.illegalAssignments) {
                            System.out.println("   " + a.getRhs());
                        }
                        overrideHashMap(vars, varsBackup);
                    }
                    //continue;

            }

         System.out.print("\n\n");
        }
        System.out.println("Program exited!");
        System.out.println("Total evaluations: "+ totalEvals);
        System.out.println("Total finished evaluations: "+ totalSuccessfulEvals);
    }
    private static void overrideHashMap(Environment vars, Environment replacer){
        vars.clear();
        vars.putAll(replacer);
    }
}

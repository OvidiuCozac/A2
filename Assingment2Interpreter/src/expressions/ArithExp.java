package expressions;

import values.Value;
import values.IntValue;
import types.IntType;
import adt.MyIDictionary;
import exceptions.MyException;

public class ArithExp implements Exp {
    private final Exp e1, e2;
    private final char op; // '+','-','*','/'
    public ArithExp(char op, Exp left, Exp right){ this.op = op; this.e1 = left; this.e2 = right; }
    @Override public Value eval(MyIDictionary<String, Value> tbl) throws MyException {
        Value v1 = e1.eval(tbl);
        if(!v1.getType().equals(new IntType())) throw new MyException("Operand1 is not an integer");
        Value v2 = e2.eval(tbl);
        if(!v2.getType().equals(new IntType())) throw new MyException("Operand2 is not an integer");
        int n1 = ((IntValue)v1).getVal();
        int n2 = ((IntValue)v2).getVal();
        switch(op){
            case '+': return new IntValue(n1 + n2);
            case '-': return new IntValue(n1 - n2);
            case '*': return new IntValue(n1 * n2);
            case '/':
                if(n2 == 0) throw new MyException("Division by 0");
                return new IntValue(n1 / n2);
            default: throw new MyException("Unknown arithmetic operator");
        }
    }
    @Override public String toString(){ return "(" + e1 + " " + op + " " + e2 + ")"; }
}

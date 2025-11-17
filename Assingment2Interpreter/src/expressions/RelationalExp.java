package expressions;

import adt.MyIDictionary;
import exceptions.MyException;
import types.IntType;
import values.BoolValue;
import values.IntValue;
import values.Value;

public class RelationalExp implements Exp {
    private final Exp e1, e2;
    private final String op;
    public RelationalExp(String op, Exp left, Exp right){
        this.op = op; this.e1 = left; this.e2 = right;
    }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl) throws MyException {
        Value v1 = e1.eval(tbl);
        if(!v1.getType().equals(new IntType())) throw new MyException("First operand is not an integer");
        Value v2 = e2.eval(tbl);
        if(!v2.getType().equals(new IntType())) throw new MyException("Second operand is not an integer");
        int n1 = ((IntValue)v1).getVal();
        int n2 = ((IntValue)v2).getVal();

        switch (op) {
            case "<": return new BoolValue(n1 < n2);
            case "<=": return new BoolValue(n1 <= n2);
            case "==": return new BoolValue(n1 == n2);
            case "!=": return new BoolValue(n1 != n2);
            case ">": return new BoolValue(n1 > n2);
            case ">=": return new BoolValue(n1 >= n2);
            default: throw new MyException("Unknown relational operator: " + op);
        }
    }

    @Override public String toString(){ return "(" + e1 + " " + op + " " + e2 + ")"; }
}

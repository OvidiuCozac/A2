package expressions;
import values.Value;

public class ValueExp implements Exp {
    private final Value val;
    public ValueExp(Value v){ val = v; }
    @Override public Value eval(adt.MyIDictionary<String, Value> tbl) { return val; }
    @Override public String toString(){ return val.toString(); }
}

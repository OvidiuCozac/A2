package expressions;

import values.Value;
import adt.MyIDictionary;
import exceptions.MyException;

public class VarExp implements Exp {
    private final String id;
    public VarExp(String id){ this.id = id; }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl) throws MyException {
        try {
            return tbl.lookup(id);
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }
    }

    @Override
    public String toString(){ return id; }
}

package expressions;

import values.Value;
import adt.MyIDictionary;
import exceptions.MyException;

public interface Exp {
    Value eval(MyIDictionary<String, Value> tbl) throws MyException;
    String toString();
}

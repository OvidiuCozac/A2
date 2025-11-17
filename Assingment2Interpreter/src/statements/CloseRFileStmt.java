package statements;

import adt.MyIFileTable;
import exceptions.MyException;
import prgstate.PrgState;
import expressions.Exp;
import values.Value;
import values.StringValue;
import java.io.BufferedReader;
import java.io.IOException;

public class CloseRFileStmt implements IStmt {
    private final Exp exp;
    public CloseRFileStmt(Exp e){ this.exp = e; }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        Value v = exp.eval(state.getSymTable());
        if(!v.getType().equals(new types.StringType()))
            throw new MyException("closeRFile: expression is not a string");
        StringValue sv = (StringValue)v;
        MyIFileTable ft = state.getFileTable();
        if(!ft.isDefined(sv))
            throw new MyException("closeRFile: file not opened: " + sv.getVal());
        BufferedReader br = ft.lookup(sv);
        try {
            br.close();
            ft.remove(sv);
        } catch (IOException e) {
            throw new MyException("closeRFile: IO error: " + e.getMessage());
        }
        return state;
    }

    @Override public String toString(){ return "closeRFile(" + exp + ")"; }
}

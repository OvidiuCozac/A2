package statements;

import adt.MyIFileTable;
import adt.MyIDictionary;
import exceptions.MyException;
import prgstate.PrgState;
import expressions.Exp;
import values.Value;
import values.StringValue;
import values.IntValue;
import java.io.BufferedReader;
import java.io.IOException;

public class ReadFileStmt implements IStmt {
    private final Exp exp;
    private final String varName;
    public ReadFileStmt(Exp e, String varName){ this.exp = e; this.varName = varName; }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, Value> symTbl = state.getSymTable();
        if(!symTbl.isDefined(varName)) throw new MyException("readFile: variable not declared: " + varName);
        Value varValue;
        try {
            varValue = symTbl.lookup(varName);
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }

        if(!varValue.getType().equals(new types.IntType()))
            throw new MyException("readFile: variable " + varName + " is not of type int");


        Value v = exp.eval(symTbl);
        if(!v.getType().equals(new types.StringType())) throw new MyException("readFile: expression is not a string");

        StringValue sv = (StringValue)v;
        MyIFileTable ft = state.getFileTable();
        if(!ft.isDefined(sv)) throw new MyException("readFile: file not opened: " + sv.getVal());
        BufferedReader br = ft.lookup(sv);
        try {
            String line = br.readLine();
            int value;
            if(line == null) value = 0;
            else value = Integer.parseInt(line.trim());
            symTbl.update(varName, new IntValue(value));
        } catch (IOException e) {
            throw new MyException("readFile: IO error: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new MyException("readFile: invalid integer in file: " + e.getMessage());
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }
        return state;
    }

    @Override public String toString(){ return "readFile(" + exp + ", " + varName + ")"; }
}

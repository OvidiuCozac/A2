package prgstate;

import adt.MyIStack;
import adt.MyIDictionary;
import adt.MyIList;
import statements.IStmt;
import values.Value;
import adt.MyIFileTable;

public class PrgState {
    private final MyIStack<IStmt> exeStack;
    private final MyIDictionary<String, Value> symTable;
    private final MyIList<Value> out;
    private final IStmt originalProgram;
    private final MyIFileTable fileTable; // new

    public PrgState(MyIStack<IStmt> stk, MyIDictionary<String, Value> symtbl, MyIList<Value> out, MyIFileTable fileTable, IStmt prg) {
        this.exeStack = stk;
        this.symTable = symtbl;
        this.out = out;
        this.fileTable = fileTable;
        this.originalProgram = prg; // deep copy not implemented for brevity
        stk.push(prg);
    }

    public MyIStack<IStmt> getStk(){ return exeStack; }
    public MyIDictionary<String, Value> getSymTable(){ return symTable; }
    public MyIList<Value> getOut(){ return out; }
    public IStmt getOriginalProgram(){ return originalProgram; }
    public MyIFileTable getFileTable(){ return fileTable; }

    @Override public String toString() {
        return "ExeStack: " + exeStack + "\nSymTable: " + symTable + "\nOut: " + out + "\nFileTable: " + fileTable + "\nProgram: " + originalProgram;
    }
}

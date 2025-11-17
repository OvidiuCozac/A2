package statements;
import prgstate.PrgState;
import values.Value;
import adt.MyIDictionary;
import expressions.Exp;

public class AssignStmt implements IStmt {
    private final String id;
    private final Exp exp;

    public AssignStmt(String id, Exp e){ this.id = id; this.exp = e; }

    @Override
    public PrgState execute(PrgState state) throws Exception {
        MyIDictionary<String, Value> symTbl = state.getSymTable();
        if(!symTbl.isDefined(id))
            throw new Exception("Variable " + id + " is not declared");
        Value val = exp.eval(symTbl);
        Value existing = symTbl.lookup(id);
        if(!val.getType().equals(existing.getType()))
            throw new Exception("Type mismatch for " + id);
        symTbl.update(id, val);
        return state;
    }

    @Override
    public String toString(){ return id + " = " + exp; }
}

package statements;
import adt.MyIList;
import prgstate.PrgState;
import values.Value;
import expressions.Exp;
public class PrintStmt implements IStmt {
    private final Exp exp;
    public PrintStmt(Exp e){ exp = e; }
    @Override public PrgState execute(PrgState state) throws Exception {
        Value v = exp.eval(state.getSymTable());
        MyIList<Value> out = state.getOut();
        out.add(v);
        return state;
    }
    @Override public String toString(){ return "Print(" + exp + ")"; }
}

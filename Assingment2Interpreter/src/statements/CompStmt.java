package statements;
import adt.MyIStack;
import prgstate.PrgState;

public class CompStmt implements IStmt {
    private final IStmt first, snd;
    public CompStmt(IStmt f, IStmt s){
        first = f;
        snd = s;
    }
    @Override public PrgState execute(PrgState state) throws Exception {
        MyIStack<IStmt> stk = state.getStk();
        stk.push(snd);
        stk.push(first);
        return state;
    }
    @Override public String toString(){ return "(" + first + ";" + snd + ")"; }
}

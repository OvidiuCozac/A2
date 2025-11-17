package statements;
import prgstate.PrgState;
import values.Value;
import values.BoolValue;
import adt.MyIStack;
import expressions.Exp;
public class IfStmt implements IStmt {
    private final Exp exp;
    private final IStmt thenS, elseS;
    public IfStmt(Exp e, IStmt t, IStmt el){ exp = e; thenS = t; elseS = el; }
    @Override public PrgState execute(PrgState state) throws Exception {
        Value cond = exp.eval(state.getSymTable());
        if(!cond.getType().toString().equals("bool")) throw new Exception("conditional expr is not a boolean");
        boolean b = ((BoolValue)cond).getVal();
        MyIStack<IStmt> stk = state.getStk();
        if(b) stk.push(thenS); else stk.push(elseS);
        return state;
    }
    @Override public String toString(){ return "(IF(" + exp + ") THEN(" + thenS + ") ELSE(" + elseS + "))"; }
}

package controller;

import repo.IRepo;
import prgstate.PrgState;
import statements.IStmt;
import adt.MyIStack;
import exceptions.MyException;

public class Controller {
    private final IRepo repo;
    private boolean display = true;
    public Controller(IRepo r){ repo = r; }
    public void setDisplay(boolean d){ display = d; }

    public PrgState oneStep(PrgState state) throws MyException {
        MyIStack<IStmt> stk = state.getStk();
        if(stk.isEmpty()) throw new MyException("prgstate stack is empty");
        IStmt crtStmt;
        try {
            crtStmt = stk.pop();
            return crtStmt.execute(state);
        } catch (Exception e) {
            // wrap any exception in MyException
            throw new MyException(e.getMessage());
        }
    }

    public void allSteps() throws MyException {
        PrgState prg = repo.getCrtPrg();
        repo.logPrgStateExec();
        while(!prg.getStk().isEmpty()){
            oneStep(prg);
            repo.logPrgStateExec();
        }
        System.out.println("Program finished. Output: " + prg.getOut());
    }
}

package repo;

import prgstate.PrgState;
import exceptions.MyException;

public interface IRepo {
    PrgState getCrtPrg();
    void logPrgState() throws Exception;
    void logPrgStateExec() throws MyException; // new method
}

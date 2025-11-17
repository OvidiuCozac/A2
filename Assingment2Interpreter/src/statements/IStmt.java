package statements;

import prgstate.PrgState;

public interface IStmt {
    PrgState execute(PrgState state) throws Exception;
    String toString();
}

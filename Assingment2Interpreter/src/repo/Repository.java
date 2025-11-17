package repo;

import prgstate.PrgState;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.io.File;
import java.io.BufferedReader;
import java.util.Map.Entry;
import exceptions.MyException;
import adt.MyIFileTable;
import values.StringValue;
import values.Value;

public class Repository implements IRepo {
    private final PrgState prg;
    private final String logFilePath;

    public Repository(PrgState p, String logFilePath){
        prg = p;
        this.logFilePath = logFilePath;
    }

    @Override public PrgState getCrtPrg(){ return prg; }

    @Override public void logPrgState() throws Exception {
        System.out.println("=== Program State ===");
        System.out.println(prg);
    }

    @Override
    public void logPrgStateExec() throws MyException {
        try(PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
            logFile.println("ExeStack:");
            logFile.println(prg.getStk().toString());
            logFile.println("SymTable:");
            logFile.println(prg.getSymTable().toString());
            logFile.println("Out:");
            logFile.println(prg.getOut().toString());
            logFile.println("FileTable:");
            logFile.println(prg.getFileTable().toString());
            logFile.println("--------------------------------------------------");
        } catch (IOException e) {
            throw new MyException("Logging failed: " + e.getMessage());
        }
    }
}

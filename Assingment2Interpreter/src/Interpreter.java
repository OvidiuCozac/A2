import adt.MyDictionary;
import adt.MyList;
import adt.MyStack;
import adt.MyFileTable;
import controller.Controller;
import prgstate.PrgState;
import repo.Repository;
import statements.*;
import expressions.*;
import types.*;
import values.*;
import view.*;

public class Interpreter {
    public static void main(String[] args) throws Exception {
        // Example1: int v; v=2; Print(v)
        IStmt ex1 = new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExp(new IntValue(2))),
                        new PrintStmt(new VarExp("v"))
                )
        );

        // Example2: int a; int b; a=2+3*5; b=a-4/2 + 7; Print(b)
        IStmt ex2 = new CompStmt(
                new VarDeclStmt("a", new IntType()),
                new CompStmt(
                        new VarDeclStmt("b", new IntType()),
                        new CompStmt(
                                new AssignStmt("a",
                                        new ArithExp('+',
                                                new ValueExp(new IntValue(2)),
                                                new ArithExp('*', new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5)))
                                        )
                                ),
                                new CompStmt(
                                        new AssignStmt("b",
                                                new ArithExp('+',
                                                        new ArithExp('-', new VarExp("a"),
                                                                new ArithExp('/', new ValueExp(new IntValue(4)), new ValueExp(new IntValue(2)))
                                                        ),
                                                        new ValueExp(new IntValue(7))
                                                )
                                        ),
                                        new PrintStmt(new VarExp("b"))
                                )
                        )
                )
        );

        // Example3: bool a; int v; a=true; (If a Then v=2 Else v=3); Print(v)
        IStmt ex3 = new CompStmt(
                new VarDeclStmt("a", new BoolType()),
                new CompStmt(
                        new VarDeclStmt("v", new IntType()),
                        new CompStmt(
                                new AssignStmt("a", new ValueExp(new BoolValue(true))),
                                new CompStmt(
                                        new IfStmt(new VarExp("a"), new AssignStmt("v", new ValueExp(new IntValue(2))),
                                                new AssignStmt("v", new ValueExp(new IntValue(3)))),
                                        new PrintStmt(new VarExp("v"))
                                )
                        )
                )
        );

        // Example4: bool a; bool b; a = true; b = false; print(a and b); print(a or b);
        IStmt ex4 = new CompStmt(
                new VarDeclStmt("a", new BoolType()),
                new CompStmt(
                        new VarDeclStmt("b", new BoolType()),
                        new CompStmt(
                                new AssignStmt("a", new ValueExp(new BoolValue(true))),
                                new CompStmt(
                                        new AssignStmt("b", new ValueExp(new BoolValue(false))),
                                        new CompStmt(
                                                new PrintStmt(new LogicExp("and", new VarExp("a"), new VarExp("b"))),
                                                new PrintStmt(new LogicExp("or", new VarExp("a"), new VarExp("b")))
                                        )
                                )
                        )
                )
        );

        // Example5: int x; int y; x = 5; y = 7; print(x < y); print(x == y); print(x >= y);
        IStmt ex5 = new CompStmt(
                new VarDeclStmt("x", new IntType()),
                new CompStmt(
                        new VarDeclStmt("y", new IntType()),
                        new CompStmt(
                                new AssignStmt("x", new ValueExp(new IntValue(5))),
                                new CompStmt(
                                        new AssignStmt("y", new ValueExp(new IntValue(7))),
                                        new CompStmt(
                                                new PrintStmt(new RelationalExp("<", new VarExp("x"), new VarExp("y"))),
                                                new CompStmt(
                                                        new PrintStmt(new RelationalExp("==", new VarExp("x"), new VarExp("y"))),
                                                        new PrintStmt(new RelationalExp(">=", new VarExp("x"), new VarExp("y")))
                                                )
                                        )
                                )
                        )
                )
        );




        // File example
        IStmt fileEx = new CompStmt(
                new VarDeclStmt("varf", new StringType()),
                new CompStmt(
                        new AssignStmt("varf", new ValueExp(new StringValue("test.in"))),
                        new CompStmt(
                                new OpenRFileStmt(new VarExp("varf")),
                                new CompStmt(
                                        new VarDeclStmt("varc", new IntType()),
                                        new CompStmt(
                                                new ReadFileStmt(new VarExp("varf"), "varc"),
                                                new CompStmt(
                                                        new PrintStmt(new VarExp("varc")),
                                                        new CompStmt(
                                                                new ReadFileStmt(new VarExp("varf"), "varc"),
                                                                new CompStmt(
                                                                        new PrintStmt(new VarExp("varc")),
                                                                        new CloseRFileStmt(new VarExp("varf"))
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );




        PrgState prg1 = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyFileTable(), ex1);
        PrgState prg2 = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyFileTable(), ex2);
        PrgState prg3 = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyFileTable(), ex3);
        PrgState prg4 = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyFileTable(), fileEx);
        PrgState prg5 = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyFileTable(), ex4);
        PrgState prg6 = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(), new MyFileTable(), ex5);



        Repository repo1 = new Repository(prg1, "log1.txt");
        Repository repo2 = new Repository(prg2, "log2.txt");
        Repository repo3 = new Repository(prg3, "log3.txt");
        Repository repo4 = new Repository(prg4, "log4.txt");
        Repository repo5 = new Repository(prg5, "log5.txt");
        Repository repo6 = new Repository(prg6, "log6.txt");



        Controller ctr1 = new Controller(repo1);
        Controller ctr2 = new Controller(repo2);
        Controller ctr3 = new Controller(repo3);
        Controller ctr4 = new Controller(repo4);
        Controller ctr5 = new Controller(repo5);
        Controller ctr6 = new Controller(repo6);


        TextMenu menu = new TextMenu();
        menu.addCommand(new ExitCommand("0", "exit"));
        menu.addCommand(new RunExample("1", ex1.toString(), ctr1));
        menu.addCommand(new RunExample("2", ex2.toString(), ctr2));
        menu.addCommand(new RunExample("3", ex3.toString(), ctr3));
        menu.addCommand(new RunExample("4", fileEx.toString(), ctr4));
        menu.addCommand(new RunExample("5", ex4.toString(), ctr5));
        menu.addCommand(new RunExample("6", ex5.toString(), ctr6));
        menu.show();
    }
}

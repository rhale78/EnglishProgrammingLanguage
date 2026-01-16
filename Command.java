import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

abstract class Command
{
    protected int linenumber;
    protected int nextlinenumber;
    protected String name;
    protected Vector parameters;
    protected VariableList varlist;
    static protected Program prog;
    boolean skip;
    boolean invisible;
    
    Command(String name)
    {
        this.name=name;
        linenumber=0;
        parameters=new Vector();
        varlist=new VariableList();
        setProgram(ProgramPanel.getEditorPanel().getProgram());
        skip=false;
        invisible=false;
    }
    
    Command(String name, int linenumber)
    {
        this.name=name;
        this.linenumber=linenumber;
        nextlinenumber=linenumber+1;
        parameters=new Vector();
        varlist=new VariableList();
        setProgram(ProgramPanel.getEditorPanel().getProgram());
        skip=false;
        invisible=false;
    }
    
    public void setInvisible(boolean invisible)
    {
        this.invisible=invisible;
    }
    
    public boolean getInvisible()
    {
        return invisible;
    }
    
    public void setProgram(Program prog)
    {
        this.prog=prog;
    }
    
    static public Program getProgram()
    {
        return prog;
    }
    
    public void setParameters(Vector params)
    {
        parameters=params;
    }
    
    public Vector getParameters()
    {
        return parameters;
    }
    
    public String getParameter(int location)
    {
        return (String)parameters.elementAt(location);
    }

    public void addParameter(Object parameter)
    {
        parameters.addElement(parameter);
    }
    
    public void setVariableList(VariableList list)
    {
        varlist=list;
    }
    
    public VariableList getVariableList()
    {
        return varlist;
    }
    
    public boolean checkVariableExists(String var)
    {
        Variable tmp=prog.getVariableList().findVariable(var);
        if(tmp!=null)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    abstract void execute() throws Exception;
    
    abstract void explain();
    
    //abstract void parse() throws Exception;
    
    public int getLineNumber()
    {
        return linenumber;
    }
    
    public void setLineNumber(int line)
    {
        linenumber=line;
    }
    
    public int getNextLineNumber()
    {
        return nextlinenumber;
    }
    
    public void setNextLineNumber(int line)
    {
        nextlinenumber=line;
    }
    
    public void dump()
    {
        System.out.print(linenumber+". "+name+" ");
        for(int j=0;j<parameters.size();j++)
        {
            System.out.print(parameters.elementAt(j).toString()+" ");
        }
        System.out.println("->"+nextlinenumber);
    }
    
    public String toString()
    {
        return name;
    }

    public boolean getSkip()
    {
        return skip;
    }
}

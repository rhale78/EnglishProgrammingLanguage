import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

abstract class Value
{
    protected boolean isVariable;
    protected String name;
    protected String value;
    
    static VariableList progVarList;
    
    Value(String name, boolean isVariable)
    {
        this.name=name;
        this.isVariable=isVariable;
    }
    
    static void setProgramVariableList(VariableList proglist)
    {
        System.out.println(proglist);
        progVarList=proglist;
    }
    
    abstract int getValue() throws Exception;
    abstract void setValue(String value) throws Exception;
    
    public String getName()
    {
        return name;
    }
    
    public boolean getIsVariable()
    {
        return isVariable;
    }
}
    

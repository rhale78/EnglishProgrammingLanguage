import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class VariableValue extends Value
{
    protected VariableList varlist;
    
    VariableValue(String name,VariableList varlist)
    {
        super(name,true);
        this.varlist=progVarList;
    }
    
    int getValue() throws Exception
    {
        Variable tmp=progVarList.findVariable(name);
        if(tmp==null)
        {
            throw new RuntimeException("Variable "+name+" not found.");
        }
        
        try
        {
            return Integer.parseInt(tmp.getValue());
        }
        catch(Exception e)
        {
            throw new RuntimeException("Variable "+name+" not initialized.");
        }
    }
    
    void setValue(String value) throws Exception
    {
        varlist.updateVariable(name,value);
        this.value=value;
    }
    
    public String toString()
    {
        try
        {
            return "(VAR)"+name+"="+getValue();
        }
        catch(Exception e)
        {
        }
        return "";
    }
}

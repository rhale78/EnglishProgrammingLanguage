import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class VariableList
{
    protected Vector list;
    protected VariableDisplay vardisplay;
    
    VariableList()
    {
        list=new Vector();
    }
    
    VariableList(Vector lst)
    {
        list=new Vector();
        int sze=lst.size();
        for(int j=0;j<=sze;j++)
        {
            Object tmp=lst.elementAt(j);
            if(tmp instanceof Variable)
            {
                list.add((Variable)tmp);
            }
            else if (tmp instanceof VariableBox)
            {
                list.add((Variable)(((VariableBox)tmp).getVariable()));
            }
        }
    }
    
    VariableList(Variable var)
    {
        list=new Vector();
        list.add(var);
    }
    
    public void setVariableDisplay(VariableDisplay vardisp)
    {
        vardisplay=vardisp;
        if(vardisplay!=null)
        {
            vardisplay.add(list);
        }
    }
    
    public void add(Variable var)
    {
        list.add(var);
        if(vardisplay!=null)
        {
            vardisplay.add(var);
        }
    }
    
    public void add(VariableBox varbox)
    {
        list.add(varbox.getVariable());
        if(vardisplay!=null)
        {
            vardisplay.add(varbox);
        }
    }
    
    public void updateVariable(String varname, String value) throws Exception
    {
        int sze=list.size();
        for(int j=0;j<sze;j++)
        {
            Variable tmp=(Variable)list.elementAt(j);
            if(tmp.getName().equals(varname))
            {
                tmp.setValue(value);
                return;
            }
        }
        throw new RuntimeException("Variable "+varname+" not found.");
    }
    
    public Variable findVariable(String varname)
    {
        int sze=list.size();
        for(int j=0;j<sze;j++)
        {
            Variable tmp=(Variable)list.elementAt(j);
            if(tmp.getName().equals(varname))
            {
                return tmp;
            }
        }
        return null;
    }
    
    public int size()
    {
        return list.size();
    }
    
    public Vector getList()
    {
        return list;
    }
    
    public void removeAll()
    {
        list.removeAllElements();
    }
    
    public static void setHistory(boolean history)
    {
        Variable.setHistory(history);
        VariableBox.setHistory(history);
    }
}

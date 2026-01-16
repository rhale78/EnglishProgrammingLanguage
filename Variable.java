import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class Variable
{
    protected String name;
    protected String currentValue;
    protected Vector pastValue;
    protected VariableBox link;
    
    Variable()
    {
        name=new String("NoName");
        currentValue=new String("Unknown");
        pastValue=new Vector();
    }

    Variable(String nme)
    {
        setName(nme);
        currentValue=new String("Unknown");
        pastValue=new Vector();
    }
    
    Variable(String nme, String vlue)
    {
        setName(nme);
        currentValue=vlue;        
        pastValue=new Vector();
    }
    
    public String getName()
    {
        return name;
    }
    
    public String getValue()
    {
        return currentValue;
    }

    public Vector getPastValues()
    {
        return pastValue;
    }
    
    public void setName(String nme)
    {
        name=nme;
    }
    
    public void setValue(String vlue)
    {
        pastValue.add(new String(currentValue));
        currentValue=vlue;
        if(!link.equals(null))
        {
            link.repaint();
        }
    }
    
    public String toString()
    {
        return getName();
    }
    
    public void setLink(VariableBox box)
    {
        link=box;
    }
    
    public VariableBox getLink()
    {
        return link;
    }
    
    public static void setHistory(boolean history)
    {
        VariableBox.setHistory(history);
    }
}


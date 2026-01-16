import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class IfCommand extends Command
{
    boolean hasExecuted;
    boolean value;
    Command thenCommand;    
    Command elseCommand;
    
    IfCommand(int linenumber)
    {
        super("If",linenumber);
        hasExecuted=false;
        value=false;
    }
    
    void execute() throws Exception 
    {
        Value rel1=(Value)parameters.elementAt(0);
        Value rel2=(Value)parameters.elementAt(2);
        thenCommand=(Command)parameters.elementAt(3);
        String relation=(String)parameters.elementAt(1);
        try
        {
            elseCommand=(Command)parameters.elementAt(4);
        }
        catch(Exception e)
        {
            elseCommand=null;
        }
        
        try
        {
            if(relation.equals("<"))
            {
                if(rel1.getValue()<rel2.getValue())
                {
                    value=true;
                    if(hasExecuted==false)
                    {
                        hasExecuted=true;
                    }
                }
                else
                {
                    value=false;
                    nextlinenumber=linenumber+1;
                }
            }
            else if(relation.equals(">"))
            {
                if(rel1.getValue()>rel2.getValue())
                {
                    value=true;
                    if(hasExecuted==false)
                    {
                        hasExecuted=true;
                    }
                }
                else
                {
                    value=false;
                    nextlinenumber=linenumber+1;
                }
            }
            else if(relation.equals("="))
            {
                if(rel1.getValue()==rel2.getValue())
                {
                    value=true;
                    if(hasExecuted==false)
                    {
                        hasExecuted=true;
                    }
                }
                else
                {
                    value=false;
                    nextlinenumber=linenumber+1;
                }
            }
            else if(relation.equals("<="))
            {
                if(rel1.getValue()<=rel2.getValue())
                {
                    value=true;
                    if(hasExecuted==false)
                    {
                        hasExecuted=true;
                    }
                }
                else
                {
                    value=false;
                    nextlinenumber=linenumber+1;
                }
            }
            else if(relation.equals(">="))
            {
                if(rel1.getValue()>=rel2.getValue())
                {
                    value=true;
                    if(hasExecuted==false)
                    {
                        hasExecuted=true;
                    }
                }
                else
                {
                    value=false;
                    nextlinenumber=linenumber+1;
                }
            }
            else if(relation.equals("!="))
            {
                if(rel1.getValue()!=rel2.getValue())
                {
                    value=true;
                    if(hasExecuted==false)
                    {
                        hasExecuted=true;
                    }
                }
                else
                {
                    value=false;
                    nextlinenumber=linenumber+1;
                }
            }
        }
        catch(Exception e)
        {
        }
    }
    
    void explain() 
    {
    }
    
    public boolean getValue()
    {
        return value;
    }
    
    public Command getTrueCommand()
    {
        thenCommand.setInvisible(true);
        return thenCommand;
    }
    
    public Command getFalseCommand()
    {
        return null;
    }
}

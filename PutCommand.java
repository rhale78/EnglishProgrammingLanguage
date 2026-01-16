import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class PutCommand extends Command
{
    Value from;
    Value to;
    
    PutCommand(int linenumber)
    {
        super("Put",linenumber);
    }
    
    void execute() throws Exception 
    {
        from=(Value)parameters.elementAt(0);
        to=(Value)parameters.elementAt(1);
        
        if (checkVariableExists(from.getName())==false&&from.getIsVariable()==true)
        {
            throw new RuntimeException("Variable does not exist.",linenumber);
        }
        if (checkVariableExists(to.getName())==false)
        {
            throw new RuntimeException("Variable does not exist.",linenumber);
        }

        
        VariableList tmp=prog.getVariableList();
        try
        {
            tmp.updateVariable(to.getName(),from.getValue()+"");
        }
        catch(Exception e)
        {
            e.printStackTrace();
            throw new RuntimeException("Cannot update a constant.",linenumber);
        }
    }
    
    void explain() 
    {
        from=(Value)parameters.elementAt(0);
        to=(Value)parameters.elementAt(1);
        
        if(from.getIsVariable())
        {
            try
            {
                System.out.println("Copying the value "+from.getValue()+" from the variable named "+from.getName()+" and placing it into the variable named "+to.getName()+".");
            }
            catch (Exception e)
            {
            }
        }
        else
        {
            try
            {
                System.out.println("Putting the number "+from.getValue()+" into the variable "+to.getName()+".");
            }
            catch(Exception e)
            {
            }
        }
    }
}




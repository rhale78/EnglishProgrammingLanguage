import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class DivisionCommand extends Command
{
    Value from1;
    Value from2;
    Value to;
    
    DivisionCommand(int linenumber)
    {
        super("Division",linenumber);
    }
    
    void execute() throws Exception 
    {
        from1=(Value)parameters.elementAt(0);
        from2=(Value)parameters.elementAt(1);
        to=(Value)parameters.elementAt(2);

        if (checkVariableExists(from1.getName())==false&&from1.getIsVariable()==true)
        {
            throw new RuntimeException("Variable "+from1.getName()+" does not exist.",linenumber);
        }
        if (checkVariableExists(from2.getName())==false&&from2.getIsVariable()==true)
        {
            throw new RuntimeException("Variable "+from2.getName()+" does not exist.",linenumber);
        }
        if (checkVariableExists(to.getName())==false)
        {
            throw new RuntimeException("Variable "+to.getName()+" does not exist.",linenumber);
        }
        
        VariableList tmp=prog.getVariableList();
        
        try
        {
            if(from2.getValue()==0)
            {
                throw new RuntimeException("Division by zero.",linenumber);
            }
            tmp.updateVariable(to.getName(),(from1.getValue()/from2.getValue())+"");
        }
        catch(Exception e)
        {
            throw new RuntimeException("Cannot update a constant.",linenumber);
        }

    }
    
    void explain() 
    {
        from1=(Value)parameters.elementAt(0);
        from2=(Value)parameters.elementAt(1);
        to=(Value)parameters.elementAt(2);
        
        String tmp="Dividing the ";
        
        try
        {
            if(from1.getIsVariable())
            {
                tmp=tmp+"value of "+from1.getValue()+" from the variable "+from1.getName()+" by the ";
            }
            else
            {
                tmp=tmp+"number "+from1.getValue()+" by the ";
            }

            if(from2.getIsVariable())
            {
                tmp=tmp+"value of "+from2.getValue()+" from the variable "+from2.getName()+" and placing the quotient into the variable named "+to.getName()+".";
            }
            else
            {
                tmp=tmp+"number "+from2.getValue()+" and placing the quotient into the variable named "+to.getName()+".";
            }
        }
        catch(Exception e)
        {
        }
        System.out.println(tmp);
    }
}





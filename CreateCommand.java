import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class CreateCommand extends Command
{
    CreateCommand(int linenumber)
    {
        super("Create",linenumber);
    }
    
    void execute() throws Exception 
    {
        String name=(String)parameters.elementAt(0);
        if (checkVariableExists(name)==false)
        {
            Variable tmp=new Variable(name);
            varlist.add(tmp);
            prog.addVariable(tmp);    
        }
        else
        {
            throw new RuntimeException("Variable already exists.",linenumber);
        }
    }
    
    void explain() 
    {
        System.out.println("Creating a variable named "+parameters.elementAt(0)+" and setting it to unknown.");
    }
}



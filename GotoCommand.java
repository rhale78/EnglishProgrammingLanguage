import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class GotoCommand extends Command
{
    GotoCommand(int linenumber)
    {
        super("Goto",linenumber);
    }
    
    void execute() throws Exception 
    {
        String number=(String)parameters.elementAt(0);
        super.nextlinenumber=(Integer.parseInt(number))-1;   //line numbers are offset by 1 [base 0]
    }
    
    void explain() 
    {
        System.out.println("Going to line number "+parameters.elementAt(0)+".");
    }
}




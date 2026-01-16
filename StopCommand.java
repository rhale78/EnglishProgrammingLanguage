import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class StopCommand extends Command
{
    StopCommand(int linenumber)
    {
        super("Stop",linenumber);
    }
    
    void execute() throws Exception 
    {
        super.nextlinenumber=-1;
    }
    
    void explain() 
    {
        System.out.println("Ending program.");
    }
}





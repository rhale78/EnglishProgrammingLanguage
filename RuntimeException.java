import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class RuntimeException extends Exception
{
    protected static JTextField errorbar;
    protected static LineNumberPanel linepanel;
    
    RuntimeException(String error)
    {
        if(errorbar!=null)
        {
            errorbar.setText("Runtime error: "+error);
        }
    }
    
    RuntimeException(String error,int linenumber)
    {
        if(linepanel!=null)
        {
            Color textcolor=linepanel.getSelectedTextColor();
            Color selectioncolor=linepanel.getSelectionColor();
        
            linepanel.setSelectedTextColor(Color.black);
            linepanel.setSelectionColor(Color.red);
        
            linepanel.highlightLine(linenumber);
        }
        
        if(errorbar!=null)
        {
            errorbar.setText("Runtime error at line number "+(linenumber+1)+": "+error);
        }
    }

    public static void setErrorBar(JTextField eb)
    {
        errorbar=eb;
    }
    
    public static void setLineNumber(LineNumberPanel line)
    {
        linepanel=line;
    }
    
}



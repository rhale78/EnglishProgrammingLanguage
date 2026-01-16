import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class LineNumberPanel extends JTextArea
{    
    LineNumberPanel()
    {
        setColumns(4);
        setLineNumbers(1,false);
        setEditable(false);
        this.setBorder(BorderFactory.createLineBorder(Color.black));
    }
    
    public void setLineNumbers(int number,boolean backwards)
    {
        if(backwards==true)
        {
            if(number!=1)
            {
                String tmp=getText();
                int tmpindex=tmp.indexOf("\n"+(number)+".");
                if(tmpindex>0)
                {
                    tmp=tmp.substring(0,tmpindex);
                }
                
                setText(tmp);
            }
        }
        else
        {
            if(number!=1)
            {
                append("\n"+(number)+".");
            }
            else
            {
                setText("1.");
            }
        }
    }

    public void forceRenumber(int number)
    {
        setText("1.");
        for(int j=1;j<number;j++)
        {
            setText(getText()+'\n'+(j+1)+".");
        }
    }
        
    public String rightJustify(int number)
    {
        int size=getColumns();
        return new String("");
        
    }
    
    public void highlightLine(int linenumber)
    {
        try
        {
            int stmp=this.getLineStartOffset(linenumber);
            int etmp=this.getLineEndOffset(linenumber);
            
            getCaret().setSelectionVisible(true);
            select(stmp,etmp-1);
        }
        catch(Exception e)
        {
        }
    }
    
    public void clearHighlight()
    {   
        try
        {
            select(0,0);
            getCaret().setSelectionVisible(false);
            repaint();
        }
        catch(Exception e)
        {
        }
    }
    
    public Dimension getMinimumSize()
    {
        return new Dimension(25,300);
    }
}

import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class EditorPanel extends JTextArea implements KeyListener
{
    LineNumberPanel linenumberpane;
    int totalLineSize;
    Parser parser;
    Program prog;
    
    boolean changed;
    
    EditorPanel()
    {
        linenumberpane=new LineNumberPanel();
        setAutoscrolls(true);
        addKeyListener(this);
        
        prog.setEditorPanel(this);
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        
        parser=new Parser();
    
        changed=false;
    }
    
    public Program getProgram()
    {
        return prog;
    }
    
    public void setProgram(Program prog)
    {
        this.prog=prog;
    }
    
    public void keyPressed(java.awt.event.KeyEvent keyEvent) 
    {
    }
    
    public void keyReleased(java.awt.event.KeyEvent keyEvent) 
    {
        if(linenumberpane.getLineCount()!=this.getLineCount())
        {
            linenumberpane.forceRenumber(getLineCount());
        }
    }
    
    public void keyTyped(java.awt.event.KeyEvent keyEvent) 
    {
        changed=true;
        
        if(keyEvent.getKeyCode()==keyEvent.VK_DELETE||keyEvent.getKeyChar()==keyEvent.VK_DELETE)
        {
            updateLineNumberPane(true);
        }

        if(keyEvent.getKeyCode()==keyEvent.VK_BACK_SPACE||keyEvent.getKeyChar()==keyEvent.VK_BACK_SPACE)
        {
            updateLineNumberPane(true);
        }
        
        if(keyEvent.getKeyCode()==keyEvent.VK_ENTER||keyEvent.getKeyChar()==keyEvent.VK_ENTER)
        {
            try
            {
                int linenumber=getCurrentLine();
                int stmp=this.getLineStartOffset(linenumber);
                int etmp=this.getLineEndOffset(linenumber);
                String line=getText().substring(stmp,etmp);
                Scanner scanner=new Scanner(line,linenumber);
                Vector data=scanner.getTokens();
                
                parser.setData(data,linenumber);
                Command cmd=null;
                try
                {
                    cmd=parser.start();
                    linenumberpane.clearHighlight();
                    JTextField error=SyntaxException.getErrorBar();
                    error.setText("");

                    if(cmd!=null)
                    {
                        prog.addCommand(cmd);
                    }
                }
                catch(Exception e)
                {
                }
            }
            catch(Exception e)
            {
            }
            updateLineNumberPane(false);
        }
    }
    
    public void updateLineNumberPane(boolean backwards)
    {     
        linenumberpane.setLineNumbers(this.getLineCount(),backwards);
    }
    
    public void forceRenumber()
    {
        linenumberpane.forceRenumber(this.getLineCount());
    }
    
    protected LineNumberPanel getLineNumberPane()
    {
        return linenumberpane;
    }
  
    protected int getCurrentLine()
    {
        try
        {
            int currpos=getCaretPosition();
            int count=getLineCount();
            for(int j=0;j<count;j++)
            {

                int spos=getLineStartOffset(j);
                int epos=getLineEndOffset(j);
                if(currpos>=spos&&currpos<=epos)
                {
                    return j;
                }
            }
        }
        catch(Exception e)
        {
        }
        
        return -1;
    }
    
    public boolean hasChanged()
    {
        return changed;
    }
    
    public void setHasChanged(boolean changed)
    {
        this.changed=changed;
    }

    public Dimension getMinimumSize()
    {
        return new Dimension(300,300);
    }
    
    public void highlightLine(int linenumber)
    {
        try
        {
            int stmp=this.getLineStartOffset(linenumber);
            int etmp=this.getLineEndOffset(linenumber);
            
            getCaret().setSelectionVisible(true);
            select(stmp,etmp);
        }
        catch(Exception e)
        {
        }
    }
    
    public void clearHighlight()
    {   
        try
        {
            new Exception("");
            select(0,0);
            getCaret().setSelectionVisible(false);
            repaint();
        }
        catch(Exception e)
        {
        }
    }

    public void reparse()
    {
        linenumberpane.clearHighlight();
        JTextField error=SyntaxException.getErrorBar();
        error.setText("");
        
        try 
         {
             for(int j=0;j<this.getLineCount();j++)
             {
                int linenumber=j;
                int stmp=this.getLineStartOffset(linenumber);
                int etmp=this.getLineEndOffset(linenumber);
                String line=getText().substring(stmp,etmp);
                Scanner scanner=new Scanner(line,linenumber);
                Vector data=scanner.getTokens();
             
                parser.setData(data,linenumber);
                Command cmd=null;
                try
                {
                    cmd=parser.start();
                    if(cmd!=null) 
                    {
                        prog.addCommand(cmd);
                    }
                }
                catch(Exception e) 
                {
                    JTextField er=SyntaxException.getErrorBar();
                    er.setText("Error: "+e.getMessage());
                }
            }
         }
         catch(Exception e) 
         {
         }
    }
}

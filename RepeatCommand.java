import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class RepeatCommand extends Command
{
    private int maxloop;
    private int currentloop;
    private boolean hasExecuted;
    private int endlinenumber;
    
    RepeatCommand(int linenumber)
    {
        super("Repeat",linenumber);
        hasExecuted=false;
    }
    
    void execute() throws Exception 
    {        
        if(hasExecuted==true)
        {
            if(maxloop==-1)
            {
                return;
            }
            else if(currentloop>=maxloop)
            {
                this.nextlinenumber=endlinenumber;
            }
            currentloop=currentloop+1;
        }
        else
        {
            hasExecuted=true;
            String le=(String)parameters.elementAt(0);

            IfCommand ifcmd=new IfCommand(linenumber+1);
            GotoCommand gotocmd=new GotoCommand(linenumber+1);
            ifcmd.setInvisible(true);
            gotocmd.setInvisible(true);
            
            int tmp=-1;
            maxloop=tmp;
            
            try
            {
                tmp=Integer.parseInt(le);
            }
            catch(Exception e)
            {
            }

            if(parameters.elementAt(1) instanceof String)
            {
                int times=Integer.parseInt((String)parameters.elementAt(1));
                maxloop=times;
                currentloop=1;
                
                gotocmd.addParameter((linenumber+1)+"");
                gotocmd.setLineNumber(linenumber);
                gotocmd.setNextLineNumber(linenumber+1);
                gotocmd.setInvisible(true);
                
                if(tmp==-1)
                {
                    prog.insertCommandAtEnd(gotocmd);
                    endlinenumber=(prog.getEditorPanel().getLineCount()-1);
                    prog.insertCommandAtEnd(new StopCommand(prog.getEditorPanel().getLineCount()-1));
                }
                else
                {
                    ifcmd.setLineNumber(linenumber+tmp);
                    gotocmd.setLineNumber(linenumber+tmp);
                    ifcmd.setNextLineNumber(linenumber+tmp+1);
                    gotocmd.setNextLineNumber(linenumber+tmp+1);
                    prog.insertCommandAtLine(gotocmd,linenumber+tmp);
                    prog.insertCommandAtEnd(new StopCommand(prog.getEditorPanel().getLineCount()-1));
                    endlinenumber=linenumber+tmp+1;
                }
            }
            else
            {
                Value rel1=(Value)parameters.elementAt(1);
                Value rel2=(Value)parameters.elementAt(3);
                String relation=(String)parameters.elementAt(2);

                gotocmd.addParameter((linenumber+1)+"");

                ifcmd.addParameter(rel1);
                ifcmd.addParameter(relation);
                ifcmd.addParameter(rel2);
                ifcmd.addParameter(gotocmd);
                ifcmd.setLineNumber(linenumber);
                ifcmd.setNextLineNumber(linenumber+1);
                
                if(tmp==-1)
                {
                    prog.insertCommandAtEnd(ifcmd);
                    endlinenumber=(prog.getEditorPanel().getLineCount()-1);
                    prog.insertCommandAtEnd(new StopCommand(prog.getEditorPanel().getLineCount()-1));
                }
                else
                {
                    ifcmd.setLineNumber(linenumber+tmp);
                    gotocmd.setLineNumber(linenumber+tmp);
                    ifcmd.setNextLineNumber(linenumber+tmp+1);
                    gotocmd.setNextLineNumber(linenumber+tmp+1);
                    prog.insertCommandAtLine(ifcmd,linenumber+tmp);
                    endlinenumber=linenumber+tmp+1;
                }
            }
        }   
    }
    
    void explain()
    {   
    }
}
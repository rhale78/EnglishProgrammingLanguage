import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class Scanner
{
    StringTokenizer tokenizer;
    String data;
    String delim;
    int linenumber;
    
    final static String DEFAULTDELIM=" \n";
    
    Scanner()
    {
        this.data=new String("");
        this.delim=new String(DEFAULTDELIM);
        linenumber=0;
    }
    
    Scanner(String data)
    {
        this.data=data;
        this.delim=new String(DEFAULTDELIM);
        tokenizer=new StringTokenizer(data);
        linenumber=0;
    }
    
    Scanner(String data, int linenumber)
    {
        this.data=data;
        this.linenumber=linenumber;
        this.delim=new String(DEFAULTDELIM);
        tokenizer=new StringTokenizer(data, delim);
    }
    
    Scanner(String data, String delim)
    {
        this.data=data;
        this.delim=delim;
        tokenizer=new StringTokenizer(data, delim);
        linenumber=0;
    }
    
    public int getLineNumber()
    {
        return linenumber;
    }
    
    public void setLineNumber(int linenumber)
    {
        this.linenumber=linenumber;
    }
    
    public Vector getTokens()
    {
        Vector tmp=new Vector();
        
        while(tokenizer.hasMoreElements()||tokenizer.hasMoreTokens())
        {
            if(tokenizer.hasMoreElements())
            {
                tmp.add(tokenizer.nextElement());
            }        if(tokenizer.hasMoreTokens())
            {
                tmp.add(tokenizer.nextToken());
            }
        }
        
        return tmp;
    }
    
    public void setString(String data)
    {
        this.data=data;
        tokenizer=new StringTokenizer(data);
    }
    
    public void setDelim(String delim)
    {
        this.delim=delim;
    }
    
    public String getNextToken(String delim)
    {
        setDelim(delim);
        if(tokenizer.hasMoreTokens()==true)
        {
            return tokenizer.nextToken(delim);
        }
        
        return null;
    }
}

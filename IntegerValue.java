import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class IntegerValue extends Value
{
    IntegerValue(String value)
    {
        super(value,false);
    }
    
    int getValue() throws Exception 
    {
        try
        {
            int tmpvalue=Integer.parseInt(name);
            this.value=""+tmpvalue;
            
            return tmpvalue;
        }
        catch(Exception e)
        {
            throw new RuntimeException("Not a number.");
        }
    }
    
    void setValue(String value) throws Exception
    {
        throw new RuntimeException("Cannot update a constant.");
    }
    
    public String toString()
    {
        try
        {
            return "(INT)"+getValue();
        }
        catch(Exception e)
        {
        }
        return null;
    }
}

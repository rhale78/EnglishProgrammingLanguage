import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class Language extends JFrame
{
    static Program program;
    static Parser parser;
    
    Language()
    {
        program=new Program();
    }
    
    static public void main(String[] args)
    {        
        new Language();
    }
    
    static public Parser getParser()
    {
        return parser;
    }
    
    static public Program getProgram()
    {
        return program;
    }
}
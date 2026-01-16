import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class ProgramPanel extends JPanel
{
    static EditorPanel program;
    LineNumberPanel linenumbers;
    GridLayout layout;
    
    ProgramPanel()
    {
        program=new EditorPanel();
        program.setColumns(40);
        
        linenumbers=program.getLineNumberPane();

        layout=new GridLayout(1,2);
        
        setBackground(Color.white);
        
        add(linenumbers);
        add(program);
    }

    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
    }
    
    public Dimension getPreferredSize()
    {
        Dimension tmp=new Dimension();
        tmp.height=(program.getPreferredSize().height+linenumbers.getPreferredSize().height+10)/2+16;
        tmp.width=program.getPreferredSize().width+linenumbers.getPreferredSize().width+10;
        return tmp;
    }
    
    public static EditorPanel getEditorPanel()
    {
        return program;
    }
}
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class VariableBox extends JPanel
{
    protected Variable current;
    protected boolean showHistory;
    protected JLabel name;
    protected ColoredVariableBox values;
    protected GridLayout layout;
    protected static boolean history;
    
    VariableBox()
    {
        current=new Variable();
        showHistory=history;
        layout=new GridLayout();
        values=new ColoredVariableBox(current);
        name=new JLabel(current.getName());
        layout.setColumns(2);
        layout.setRows(1);
        layout.setHgap(3);
        
        add(name);
        add(values);
        
        this.addMouseListener(new MouseAdapter() 
        {
            public void mouseClicked(MouseEvent e)
            {
                if(e.getClickCount()>=2)
                {
                    displayVariableContents();
                }
            }
            
            public void mouseEntered(MouseEvent e)
            {
                displayToolTip();
            }
        });
        
        display();
    }
    
    VariableBox(String nme)
    {
        current=new Variable(nme);
        showHistory=history;
        layout=new GridLayout();
        values=new ColoredVariableBox(current);
        name=new JLabel(current.getName());
        layout.setColumns(2);
        layout.setRows(1);
        layout.setHgap(3);
        add(name);
        add(values);
        
        this.addMouseListener(new MouseAdapter() 
        {
            public void mouseClicked(MouseEvent e)
            {
                if(e.getClickCount()>=2)
                {
                    displayVariableContents();
                }
            }
            
            public void mouseEntered(MouseEvent e)
            {
                displayToolTip();
            }
        });

        display();
    }
    
    VariableBox(String nme, String vlue)
    {
        current=new Variable(nme, vlue);
        System.out.println(vlue);
        showHistory=history;
        layout=new GridLayout();
        values=new ColoredVariableBox(current);
        name=new JLabel(current.getName());
        layout.setColumns(2);
        layout.setRows(1);
        layout.setHgap(3);
        add(name);
        add(values);

        this.addMouseListener(new MouseAdapter() 
        {
            public void mouseClicked(MouseEvent e)
            {
                if(e.getClickCount()>=2)
                {
                    displayVariableContents();
                }
            }
            
            public void mouseEntered(MouseEvent e)
            {
                displayToolTip();
            }            
        });
        
        display();
    }
    
    VariableBox(Variable curr)
    {
        current=curr;
        showHistory=history;
        layout=new GridLayout();
        values=new ColoredVariableBox(current);
        name=new JLabel(current.getName());
        layout.setColumns(2);
        layout.setRows(1);
        layout.setHgap(3);
        add(name);
        add(values);
        current.setLink(this);
        
        this.addMouseListener(new MouseAdapter() 
        {
            public void mouseClicked(MouseEvent e)
            {
                if(e.getClickCount()>=2)
                {
                    displayVariableContents();
                }
            }
            
            public void mouseEntered(MouseEvent e)
            {
                displayToolTip();
            }
            
        });

        display();
    }

    private void displayVariableContents()
    {
        String text="The variable "+current.getName()+" had past values of:\n";
        Vector past=current.getPastValues();
        int sze=past.size();
        if(sze>0)
        {
            text=text+(String)past.elementAt(0);
        }
        for(int j=1;j<sze;j++)
        {
            text=text+", "+past.elementAt(j);
            if(j%10==0)
            {
                text=text+"\n";
            }
        }
        if(sze>0)
        {
            text=text+"\n\nAnd has a current value of:\n";
        }
        else
        {
            text=text+"\nAnd has a current value of:\n";
        }
        text=text+current.getValue();
        JOptionPane.showMessageDialog(null,text,"Variable "+current.getName()+"'s Contents",JOptionPane.INFORMATION_MESSAGE);    
    }
    
    private void displayToolTip()
    {
        String tttext=current.getName()+"=";
        Vector past=current.getPastValues();
        int sze=past.size();
        for(int j=0;j<sze;j++)
        {
            tttext=tttext+past.elementAt(j)+", ";
        }
        tttext=tttext+current.getValue();
        setToolTipText(tttext);
    }
    
    public void setHistoryDisplay(boolean history)
    {
        showHistory=history;
        values.setHistoryDisplay(history);
        this.repaint();
        values.repaint();
    }
    
    public boolean getHistoryDisplay()
    {
        return showHistory;
    }
    
    public Variable getVariable()
    {
        return current;
    }
    
    public void display()
    {
        name=new JLabel(current.getName());
        name.setHorizontalAlignment(name.RIGHT);
        values.setHistoryDisplay(getHistoryDisplay());
        values.repaint();
    }
    
    public Dimension getPreferredSize()
    {
        Dimension dim=new Dimension();

        dim.height=30;
        dim.width=200;
        return dim;
    }
    
    public Dimension getMinimumSize()
    {
        return getPreferredSize();
    }
    
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
    }
    
    public static void setHistory(boolean hstory)
    {
        history=hstory;
    }
}

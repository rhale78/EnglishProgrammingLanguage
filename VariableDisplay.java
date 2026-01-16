import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class VariableDisplay extends JPanel
{    
    protected GridBagLayout layout;
    protected GridBagConstraints gbconstraints;
    protected VariableList list;
    protected int count;
    protected static boolean showHistory;
    
    VariableDisplay()
    {
        layout=new GridBagLayout();
        gbconstraints=new GridBagConstraints();
        list=new VariableList();
        showHistory=true;
    }
    
    VariableDisplay(Vector lst)
    {
        layout=new GridBagLayout();
        gbconstraints=new GridBagConstraints();
        setLayout(layout);
        
        list=new VariableList();
        int sze=lst.size();
        add(lst);
    }
    
    VariableDisplay(VariableList lst)
    {
        layout=new GridBagLayout();
        gbconstraints=new GridBagConstraints();
        setLayout(layout);
        
        list=lst;
        int sze=lst.size();
        add(lst);
    }
    
    VariableDisplay(VariableBox varbox)
    {
        layout=new GridBagLayout();
        gbconstraints=new GridBagConstraints();
        setLayout(layout);
        list=new VariableList();
        add(varbox);
    }
    
    VariableDisplay(Variable var)
    {
        layout=new GridBagLayout();
        gbconstraints=new GridBagConstraints();
        setLayout(layout);
        list=new VariableList();
        add(var);
    }
    
    protected void add(VariableBox varbox)
    {
        int count=list.size();
        gbconstraints.anchor=GridBagConstraints.NORTHWEST;
        gbconstraints.weightx=0;
        gbconstraints.weighty=0;
        gbconstraints.ipadx=0;
        gbconstraints.fill=GridBagConstraints.BOTH;
        gbconstraints.gridheight=GridBagConstraints.RELATIVE;
        gbconstraints.gridy=GridBagConstraints.RELATIVE;
        gbconstraints.gridwidth=0;
        gbconstraints.gridx=0;
        layout.setConstraints(varbox,gbconstraints);
        super.add(varbox);
        list.add(varbox);
    }
    
    protected void add(Variable var)
    {
        VariableBox varbox=new VariableBox(var);
        add(varbox);
    }
    
    protected void add(Vector lst)
    {
        int sze=lst.size();
        for(int j=0;j<sze;j++)
        {
            Object tmp=lst.elementAt(j);
            if (tmp instanceof Variable)
            {
                add((Variable)tmp);
            }
            else if(tmp instanceof VariableBox)
            {
                add((VariableBox)tmp);
            }
        }
    }
    
    protected void add(VariableList lst)
    {
        add(lst.getList());
        repaint();
    }
        
    
    public VariableList getVariableList()
    {
        return list;
    }
    
    public void setVariableList(VariableList list)
    {
        this.list=list;
        this.repaint();
    }
    
    public void updateVariable(String varname, String value) throws Exception
    {
        list.updateVariable(varname,value);
    }
    
    public Dimension getPreferredSize()
    {        
        Vector lst=list.getList();
        if(lst.size()<=8)
        {
            return (new Dimension(210,35*8));
        }
        else
        {
            return (new Dimension(210,35*lst.size()));
        }
    }
    
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
    }
    
    public static void setHistory(boolean history)
    {
        VariableList.setHistory(history);
    }
}

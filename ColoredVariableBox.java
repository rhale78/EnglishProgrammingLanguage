import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;
import javax.swing.border.*;

class ColoredVariableBox extends JPanel
{
    protected Variable current;
    protected boolean showHistory;
    
    protected int currentX;
    protected int currentY;
    
    protected int scroll;
    
    ColoredVariableBox()
    {
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        current=new Variable();
        showHistory=true;
        this.setPreferredSize(new Dimension(100,24));
        scroll=0;
    }
    
    ColoredVariableBox(Variable curr)
    {
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        current=curr;
        showHistory=true;
        this.setPreferredSize(new Dimension(100,24));
        scroll=0;
    }
    
    public void setHistoryDisplay(boolean history)
    {
        showHistory=history;
    }
    
    public boolean getHistoryDisplay()
    {
        return showHistory;
    }
    
    public Dimension getPreferredSize()
    {
        return (new Dimension(100,24));
    }
    
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        
        currentX=this.getBorder().getBorderInsets(this).left+2;
        currentY=this.getBorder().getBorderInsets(this).top;
        g.clearRect(currentX,currentY,getSize().width,getSize().height);
        Font f=new Font("SansSerif",Font.PLAIN,12);
        FontMetrics fm=g.getFontMetrics(f);
        g.setFont(f);
        
        if(showHistory==true)
        {
            g.setColor(Color.red);
            int sze=current.getPastValues().size();
            for(int j=scroll;j<sze;j++)
            {
                g.setColor(Color.red);
                int tempCurrentX=currentX;
                String tmp=(String)current.getPastValues().elementAt(j)+"  ";
                g.drawString(tmp,currentX,currentY+fm.getHeight());
                currentX=currentX+fm.stringWidth(tmp);
            }
        }
        g.setColor(Color.black);
        if(currentX+fm.stringWidth(current.getValue()+"  ")>=this.getBorder().getBorderInsets(this).left+this.getSize().width)
        {
            scroll=scroll+1;
            repaint();
        }
        g.drawString(current.getValue()+"  ",currentX,currentY+fm.getHeight());
        currentX=currentX+fm.stringWidth(current.getValue()+"  ");
    }
}
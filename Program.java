import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

public class Program extends JFrame
{
    final String Version="1.2";
    
    Vector commands;
    static VariableList varlist;
    
    static EditorPanel editor;
    JTextArea comments;
    String savedcomments;
    
    File filename;
    
    ProgramPanel progpanel;
    
    JButton run;
    JButton step;
    JButton stop;

    JMenuBar menubar;
    
    JFrame frame;   //for variable display
    VariableDisplay vd; //for variable display
    
    JTextField error;
    
    int currentlinenumber;
    
    int currentcommand;
    int nextcommand;
    
    int runspeed;
    
    Program()
    {
        super("E Programming Language");
        
        filename=new File("file.epl");
        savedcomments=null;
        
        this.setTitle("E Programming Language - "+filename.toString());
        
        VariableDisplay.setHistory(true);
        
        commands=new Vector();
        varlist=new VariableList();
        
        menubar=new JMenuBar();
        setupMenus();
        this.setJMenuBar(menubar);
        
        progpanel=new ProgramPanel();
        editor=ProgramPanel.getEditorPanel();
        editor.setProgram(this);
        
        //editor.setText("Create sam\nPut 0 into sam\nRepeat the following steps 5 times\nAdd 1 to sam\nIf sam is greater than 5 then Put 5 into sam\n");
        editor.forceRenumber();
        
        run=new JButton("Run");
        step=new JButton("  Step  ");
        stop=new JButton("Stop");
        
        JButton display=new JButton("Display Commands");
        
        stop.setEnabled(false);
        
        currentlinenumber=0;
        currentcommand=0;
        nextcommand=1;
        
        Value.setProgramVariableList(varlist);
        
        DividerLayout div=new DividerLayout();
        Container cp=getContentPane();
        cp.setLayout(div);
        
        JPanel buttons=new JPanel();
        
        buttons.add(run);
        buttons.add(step);
        buttons.add(stop);
        
        div.setNextCell(0,1,0,2);
        cp.add(buttons,"LR");

        comments=new JTextArea();
        comments.setRows(5);
        comments.setAutoscrolls(true);
        JScrollPane scrollComments=new JScrollPane(comments);
        scrollComments.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollComments.setPreferredSize(new Dimension(525, 150));
        scrollComments.setBorder(BorderFactory.createTitledBorder("Comments"));
        div.setNextCell(1,2,0,2);
        cp.add(scrollComments,"LRTB");
        
        JScrollPane scrollpane=new JScrollPane(progpanel);
        scrollpane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollpane.setPreferredSize(new Dimension(525, 350));
        scrollpane.setBorder(BorderFactory.createTitledBorder("Program"));
        div.setNextCell(2,3,0,2);
        cp.add(scrollpane,"LRTB");

        error=new JTextField("");
        error.setEnabled(false);
        error.setEditable(false);
        error.setDisabledTextColor(Color.black);
        
        div.setNextCell(3,4,0,2);
        cp.add(error,"LR");
        
        RuntimeException.setLineNumber(editor.getLineNumberPane());
        RuntimeException.setErrorBar(error);
        SyntaxException.setLineNumber(editor.getLineNumberPane());
        SyntaxException.setErrorBar(error);
        
        run.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                run();
            }
        });
        
        step.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                step();
            }
        });
        
        stop.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                stop();
            }
        });
        
        display.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                editor.reparse();
                for(int j=0;j<commands.size();j++)
                {
                    Command tmp=(Command)commands.elementAt(j);
                    tmp.dump();
                }
            }
        });
        
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                fileExit();
            }
        });
        
        pack();
        setVisible(true);
    }
    
    private void setupMenus()
    {
        setupFileMenu();
        setupOptionMenu();
        setupSpeedMenu();
        setupHelpMenu();
    }
    
    private void setupFileMenu()
    {
        JMenu file=new JMenu("File");
        file.setMnemonic('F');
        
        JMenuItem fileNew=new JMenuItem("New");
        fileNew.setMnemonic('N');
        fileNew.addActionListener(new ActionListener ()
        {
            public void actionPerformed(ActionEvent e)
            {
                fileNew();
            }
        });
        
        JMenuItem fileOpen=new JMenuItem("Open...");
        fileOpen.setMnemonic('O');
        fileOpen.addActionListener(new ActionListener ()
        {
            public void actionPerformed(ActionEvent e)
            {
                fileOpen();
            }
        });
        
        JMenuItem fileSave=new JMenuItem("Save");
        fileSave.setMnemonic('S');
        fileSave.addActionListener(new ActionListener ()
        {
            public void actionPerformed(ActionEvent e)
            {
                fileSave();
            }
        });
        
        JMenuItem fileSaveAs=new JMenuItem("Save As...");
        fileSaveAs.setMnemonic('A');
        fileSaveAs.addActionListener(new ActionListener ()
        {
            public void actionPerformed(ActionEvent e)
            {
                fileSaveAs();
            }
        });
        
        JMenuItem fileExit=new JMenuItem("Exit");
        fileExit.setMnemonic('x');
        fileExit.addActionListener(new ActionListener ()
        {
            public void actionPerformed(ActionEvent e)
            {
                fileExit();
            }
        });
        
        file.add(fileNew);
        file.addSeparator();
        file.add(fileOpen);
        file.addSeparator();
        file.add(fileSave);
        file.add(fileSaveAs);
        file.addSeparator();
        file.add(fileExit);
        
        menubar.add(file);
    }

    private void setupOptionMenu()
    {
        JMenu options=new JMenu("Options");
        options.setMnemonic('O');
        
        final JCheckBoxMenuItem optionsHistory=new JCheckBoxMenuItem("Show Variable History");
        optionsHistory.setState(true);
        
        optionsHistory.setMnemonic('H');
        optionsHistory.addActionListener(new ActionListener ()
        {
            public void actionPerformed(ActionEvent e)
            {
                VariableDisplay.setHistory(optionsHistory.getState());
                if(frame!=null)
                {
                    VariableList vl=varlist;
                    vd=new VariableDisplay();
                    vd.add(vl);
                    vd.setVariableList(vl);
                    vd.repaint();

                    JScrollPane sp=new JScrollPane(vd);
                    sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
                    sp.setPreferredSize(new Dimension(240,40*8));

                    Container cp=frame.getContentPane();
                    cp.removeAll();
                    cp.add(sp);    

                    frame.repaint();
                    frame.pack();
                }
            }
        });
        
        options.add(optionsHistory);
        
        menubar.add(options);
    }
    
    private void setupSpeedMenu()
    {
        JMenu speed=new JMenu("Run Speed");
        speed.setMnemonic('S');
        
        ButtonGroup bg=new ButtonGroup();
        
        JRadioButtonMenuItem speedSlow=new JRadioButtonMenuItem("Slow");
        speedSlow.setMnemonic('l');
        bg.add(speedSlow);
        setRunSpeed(1000);
        speedSlow.setSelected(true);
        speedSlow.addItemListener(new ItemListener ()
        {
            public void itemStateChanged(ItemEvent e)
            {
                AbstractButton button=(AbstractButton) e.getItem();
                if(button.isSelected())
                {
                    setRunSpeed(1000);
                }
            }
        });

        JRadioButtonMenuItem speedMedium=new JRadioButtonMenuItem("Medium");
        speedMedium.setMnemonic('M');
        bg.add(speedMedium);
        speedMedium.addItemListener(new ItemListener ()
        {
            public void itemStateChanged(ItemEvent e)
            {
                AbstractButton button=(AbstractButton) e.getItem();
                if(button.isSelected())
                {
                    setRunSpeed(500);
                }
            }
        });
        
        
        JRadioButtonMenuItem speedFast=new JRadioButtonMenuItem("Fast");
        speedFast.setMnemonic('F');
        bg.add(speedFast);
        speedFast.addItemListener(new ItemListener ()
        {
            public void itemStateChanged(ItemEvent e)
            {
                AbstractButton button=(AbstractButton) e.getItem();
                if(button.isSelected())
                {
                    setRunSpeed(0);
                }
            }
        });
        
        speed.add(speedSlow);
        speed.add(speedMedium);
        speed.add(speedFast);
        
        menubar.add(speed);
    }
    
    private void setupHelpMenu()
    {
        JMenu help=new JMenu("Help");
        help.setMnemonic('H');
        
        JMenuItem helpAbout=new JMenuItem("About");
        
        helpAbout.setMnemonic('A');
        helpAbout.addActionListener(new ActionListener ()
        {
            public void actionPerformed(ActionEvent e)
            {
                String text="The E Programming Language (EPL)\n";
                text=text+"Version "+Version+"\n";
                text=text+"\nCopyright 2002 by Randy Hale\n";
                text=text+"\nCurrent save filename= "+filename.toString();
                
                JOptionPane.showMessageDialog(null,text,"About",JOptionPane.PLAIN_MESSAGE);
            }
        });
        
        help.add(helpAbout);
        
        menubar.add(help);
    }
    
    private void setRunSpeed(int speed)
    {
        runspeed=speed;
    }
    
    private void fileNew()
    {
        if(editor.hasChanged()==true)
        {
            int choice=JOptionPane.showConfirmDialog(this,"File has been changed since last save.\n Do you wish to save?","Save?",JOptionPane.YES_NO_CANCEL_OPTION);
            if(choice==JOptionPane.CANCEL_OPTION)
            {
                return;
            }
            else if(choice==JOptionPane.YES_OPTION)
            {
                savedcomments=comments.getText();
                fileSaveAs();
            }
        }
        
        editor.setText("");
        comments.setText("");
        savedcomments=null;
        editor.updateLineNumberPane(false);
        editor.setHasChanged(false);
    }
    
    private void fileOpen()
    {
        if(editor.hasChanged()==true)
        {
            int choice=JOptionPane.showConfirmDialog(this,"File has been changed since last save.\n Do you wish to save?","Save?",JOptionPane.YES_NO_CANCEL_OPTION);
            if(choice==JOptionPane.CANCEL_OPTION)
            {
                return;
            }
            else if(choice==JOptionPane.YES_OPTION)
            {
                savedcomments=comments.getText();
                fileSaveAs();
            }
        }
        
        openFile();
        editor.setHasChanged(false);
    }
    
    private void fileSave()
    {
        saveFile();
        editor.setHasChanged(false);
    }
    
    private void fileSaveAs()
    {
        saveAsFile();
        editor.setHasChanged(false);
    }
    
    private void fileExit()
    {
        if(editor.hasChanged()==true)
        {
            int choice=JOptionPane.showConfirmDialog(this,"File has been changed since last save.\n Do you wish to save?","Save?",JOptionPane.YES_NO_CANCEL_OPTION);
            if(choice==JOptionPane.CANCEL_OPTION)
            {
                return;
            }
            else if(choice==JOptionPane.YES_OPTION)
            {
                fileSaveAs();
            }
        }
        
        System.exit(0);
    }
    
    public void addCommand(Command cmd)
    {
        commands.addElement(cmd);
    }

    public void insertCommand(Command cmd)
    {
        commands.insertElementAt(cmd,nextcommand);
    }
    
    public void insertCommand(Command cmd, int pos)
    {
        commands.insertElementAt(cmd,pos);
    }
    
    public void insertCommandAtLine(Command cmd, int line)
    {
        int pos=commands.size();
        try
        {
            pos=findCommand(line+1);
        }
        catch(Exception e)
        {
        }
        insertCommand(cmd,pos-1);
    }
        
    
    public void insertCommandAtEnd(Command cmd)
    {
        int sze=commands.size();
        commands.insertElementAt(cmd,sze);
    }
    
    public void addVariable(Variable var)
    {
        if(varlist.findVariable(var.getName())==null)
        {
            varlist.add(var);
        }
    }
    
    public void addVariable(VariableList varlist)
    {
        Vector varlistvector=varlist.getList();
        for(int j=0;j<varlistvector.size();j++)
        {
            addVariable((Variable)varlistvector.elementAt(j));
        }
    }
    
    public void run()
    {
        Runnable doRun=new Runnable()
        {
            public void run()
            {
                while(step.getText().equals("Continue"))
                {
                    step();
                    try
                    {
                        Thread.sleep(runspeed);
                    }
                    catch(Exception e)
                    {
                    }
                }
            }
        };
        
        run.setEnabled(false);
        step.setEnabled(false);
        
        step();
        Thread runProgram=new Thread(doRun,"runProgram");
        if(nextcommand!=0)
        {
            step.setText("Continue");
            runProgram.start();
        }
    }
    
    public void forceNextCommand()
    {
        nextcommand=nextcommand+1;
    }
    
    public void step()
    {
        stop.setEnabled(true);
        
        editor.clearHighlight();
        
        if(step.getText().equals("Continue"))
        {
        }
        else
        {
            commands.removeAllElements();
            editor.reparse();
            if(frame!=null)
            {
                frame.hide();
            }

            frame=null;
            vd=null;
            varlist.removeAll();
        }
        
        Command current=null;
        
        step.setText("Continue");
        
        editor.setEditable(false);
        editor.setBackground(Color.lightGray);
        
        currentcommand=nextcommand;
        
        if(currentcommand>commands.size())
        {
            stop();
            return;
        }
        else
        {
            current=(Command)commands.elementAt(currentcommand-1);
            
            try
            {
                editor.highlightLine(current.getLineNumber());
                current.execute();
                if(current instanceof IfCommand)
                {
                    IfCommand ifcmd=(IfCommand)current;
                    if(ifcmd.getValue()==true)
                    {
                        Command truecmd=ifcmd.getTrueCommand();
                        truecmd.execute();
                        current=truecmd;
                    }
                }
            }
            catch(Exception e)
            {
                stop();
            }
            
            if((current.getLineNumber()+1!=current.getNextLineNumber()))
            {
                try
                {
                    if(current.getNextLineNumber()<0)
                    {
                        stop();
                        return;
                    }
                    nextcommand=findCommand(current.getNextLineNumber());
                }
                catch(Exception e)
                {
                    error.setText(e.getMessage());
                    stop();
                }
            }
            else
            {
                nextcommand=nextcommand+1;
            }
        }
        
        VariableList vl=varlist;
        vd=new VariableDisplay();
        vd.add(vl);
        vd.setVariableList(vl);
        vd.repaint();
        
        if(frame==null)
        {
            frame=new JFrame("Variable Display");
            JScrollPane sp=new JScrollPane(vd);
            sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            sp.setPreferredSize(new Dimension(240,40*8));
            frame.setLocation(getX()+getWidth(),getY());
            frame.setVisible(true);
        }
        
        JScrollPane sp=new JScrollPane(vd);
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        sp.setPreferredSize(new Dimension(240,40*8));
        
        Container cp=frame.getContentPane();
        cp.removeAll();
        cp.add(sp);    
        
        frame.repaint();
        frame.pack();
        
        if(currentcommand-1>=0)
        {
            current=(Command)commands.elementAt(currentcommand-1);
        
            if(current.getInvisible()==true)
            {
                step();
            }
        }
    }
    
    public void stop()
    {
        stop.setEnabled(false);
        step.setEnabled(true);
        run.setEnabled(true);
        
        step.setText("  Step  ");
        
        editor.clearHighlight();
        editor.setEditable(true);
        editor.setBackground(Color.white);
        
        currentcommand=0;
        currentlinenumber=0;
        nextcommand=1;
    }
    
    static public VariableList getVariableList()
    {
        return varlist;
    }
    
    static public void setEditorPanel(EditorPanel ep)
    {
        editor=ep;
    }
    
    static public EditorPanel getEditorPanel()
    {
        return editor;
    }
    
    public int findCommand(int linenumber) throws Exception
    {
        int sze=commands.size();
        for(int j=0;j<sze;j++)
        {
            Command tmp=(Command)commands.elementAt(j);
            if(tmp.getLineNumber()==linenumber)
            {
                return j+1;
            }
        }
        throw new RuntimeException("Invalid line number.");
    }
    
    private boolean openFile()
    {
        JFileChooser fc=new JFileChooser();
        fc.setSelectedFile(filename);
        int tmp=fc.showOpenDialog(this);
        if(tmp==JFileChooser.CANCEL_OPTION)
        {
            return false;
        }
        setFilename(fc.getSelectedFile());

        fileNew();
        
        try
        {
            BufferedReader in=new BufferedReader(new FileReader(filename));
        
            int mode=0;
            String valid=in.readLine();
            if(!valid.equals("***Comments***"))
            {
                throw new Exception("Incorrect file format.");
            }
            valid=in.readLine();
            while(!(valid==null))
            {
                if(valid.equals("***Program***"))
                {
                    mode=1;
                }
                else
                {
                    valid=valid+"\n";
                    if(mode==0)
                    {
                        comments.setText(comments.getText()+valid);
                    }
                    else
                    {
                        editor.setText(editor.getText()+valid);
                    }
                }
                valid=in.readLine();
            }
            in.close();
            editor.forceRenumber();
            editor.repaint();
            return true;
        }
        catch(Exception e)
        {
            if(e.getMessage()==null)
            {
                editor.forceRenumber();
                editor.repaint();
                return true;
            }
            JOptionPane.showMessageDialog(this,"The following disk error occurred:\n"+e.getMessage(),"File I/O Error",JOptionPane.WARNING_MESSAGE);
        }
        return false;
    }
    
    private boolean saveFile()
    {
        try
        {   
            BufferedWriter out=new BufferedWriter(new FileWriter(filename));
        
            int mode=0;
            out.write("***Comments***\n");
            out.write(comments.getText()+"\n");
            out.write("***Program***\n");
            out.write(editor.getText()+"\n");
            out.close();
            return true;
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(this,"The following file error occurred:\n"+e.getMessage(),"File I/O Error",JOptionPane.WARNING_MESSAGE);
        }
        return true;
    }
    
    private void setFilename(File file)
    {
        if(file.toString().endsWith(".epl"))
        {
            filename=file;
        }
        else
        {
            filename=new File(file+".epl");
        }
        
        this.setTitle("E Programming Language - "+filename.getName());
    }
    
    private boolean saveAsFile()
    {
        JFileChooser fc=new JFileChooser();
        fc.setSelectedFile(filename);
        int tmp=fc.showSaveDialog(this);
        if(tmp==JFileChooser.CANCEL_OPTION)
        {
            return false;
        }
        
        setFilename(fc.getSelectedFile());
        if(filename.exists())
        {
            int choice=JOptionPane.showConfirmDialog(this,"The file already exists.\n Do you wish to overwrite it?","Overwrite file?",JOptionPane.YES_NO_CANCEL_OPTION);
            if(choice==JOptionPane.CANCEL_OPTION)
            {
                return false;
            }
            else if(choice==JOptionPane.YES_OPTION)
            {
                return saveFile();
            }            
            else
            {
                fc.setVisible(false);
                return saveAsFile();
            }
        }
        else
        {
            saveFile();
        }
        return false;
    }
}

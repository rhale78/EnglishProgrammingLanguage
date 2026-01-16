import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import javax.swing.*;

class Parser
{
    static Program prog;
    String token;
    int position;
    Vector data;
    int linenumber;
    
    Parser()
    {
    }
    
    Parser(Vector data, int linenumber)
    {
        setData(data,linenumber);
    }
    
    public void setProgram(Program prog)
    {
        this.prog=prog;
    }
    
    static public Program getProgram()
    {
        return prog;
    }
    
    public void setData(Vector data, int linenumber)
    {
        this.data=data;
        this.linenumber=linenumber;
        
        position=0;
    }
    
    public Command start() throws Exception
    {
        getToken();
        
        Command cmd=null;
        
        if(token!=null)
        {
            cmd=command();
        }
        return cmd;
    }
    
    protected void getToken()
    {
        if(position<data.size())
        {
            token=(String)data.elementAt(position);
            position=position+1;
        }
        else
        {
            token=null;
        }
    }
    
    protected void putBackToken()
    {
        if(position>1)
        position=position-2;
        getToken();
    }
    
    protected boolean match(String expected)
    {
        if(expected.equals(token))
        {
            getToken();
            return true;
        }
        else
        {
            return false;
        }
    }

    protected boolean checkReservedWord()
    {
        if(token.equals("Put"))
        {
            return true;
        }
        else if (token.equals("Place"))
        {
            return true;
        }
        else if (token.equals("Store"))
        {
            return true;
        }
        else if (token.equals("Quit"))
        {
            return true;
        }
        else if (token.equals("Create"))
        {
            return true;
        }
        else if (token.equals("Add"))
        {
            return true;
        }
        else if (token.equals("Subtract"))
        {
            return true;
        }
        else if (token.equals("Multiply"))
        {
            return true;
        }
        else if (token.equals("Divide"))
        {
            return true;
        }
        else if (token.equals("Repeat"))
        {
            return true;
        }
        else if (token.equals("Goto"))
        {
            return true;
        }
        else if (token.equals("Stop"))
        {
            return true;
        }
        else if (token.equals("End"))
        {
            return true;
        }
        else if(token.equals("If"))
        {
            return true;
        }
        return false;
    }

    private Command command() throws Exception
    {
        if(match("Create"))
        {
            return createCommand();
        }
        else if(match("Put"))
        {
            return putCommand();
        }
        else if (match("Place"))
        {
            return putCommand();
        }
        else if(match("Store"))
        {
            return putCommand();
        }
        else if(match("Add"))
        {
            return addCommand();
        }
        else if(match("Subtract"))
        {
            return subtractCommand();
        }
        else if(match("Multiply"))
        {
            return multiplyCommand();
        }
        else if(match("Divide"))
        {
            return divideCommand();
        }
        else if(match("Goto"))
        {
            return gotoCommand();
        }
        else if(match("Stop"))
        {
            return stopCommand();
        }
        else if(match("End"))
        {
            return stopCommand();
        }
        else if(match("Quit"))
        {
            return stopCommand();
        }
        else if(match("If"))
        {
            return ifCommand();
        }
        else if(match("Repeat"))
        {
            return repeatCommand();
        }
        else
        {
            throw new SyntaxException("Unknown command",linenumber);
        }
    }
    
    private Command createCommand() throws Exception
    {
        CreateCommand tmp=new CreateCommand(linenumber);
        
        boxPhrase();
        
        if(token!=null)
        {
            boolean valid=checkReservedWord();
            if(valid==false) 
            {
                tmp.addParameter(token);
                getToken();
                if(token==null) 
                {
                    return tmp;
                }
                else 
                {
                    throw new SyntaxException("Too many parameters...extra parameter is "+token, linenumber);
                }
            }
            else
            {
                throw new SyntaxException("Reserved word or variable already exists",linenumber);
            }
        }
        else
        {
            throw new SyntaxException("Expected more parameters.",linenumber);
        }   
    }
    
    private int mathPhrase() throws Exception
    {
        if(token!=null)
        {
            if(match("the"))
            {
                if(match("sum"))
                {
                    if(match("of"))
                    {
                        return 1;
                    }
                    else
                    {
                        throw new SyntaxException("Expected word \"of\"",linenumber);
                    }
                }
                else if(match("difference"))
                {
                    if(match("of"))
                    {
                        return 2;
                    }
                    else
                    {
                        throw new SyntaxException("Expected word \"of\"",linenumber);
                    }
                }
                else if(match("product"))
                {
                    if(match("of"))
                    {
                        return 3;
                    }
                    else
                    {
                        throw new SyntaxException("Expected word \"of\"",linenumber);
                    }
                }
                else if(match("quotient"))
                {
                    if(match("of"))
                    {
                        return 4;
                    }
                    else
                    {
                        throw new SyntaxException("Expected word \"of\"",linenumber);
                    }
                }
                else if(match("remainder"))
                {
                    if(match("of"))
                    {
                        return 5;
                    }
                    else
                    {
                        throw new SyntaxException("Expected word \"of\"",linenumber);
                    }
                }
                else
                {
                    putBackToken();
                    return 0;
                }
            }
        }
        return 0;
    }
    
    private void boxPhrase() throws Exception
    {
        if(token!=null)
        {
            if(match("the"))
            {
                if(match("box"))
                {
                    if(match("named"))
                    {
                        return;
                    }
                    else if(match("called"))
                    {
                        return;
                    }
                    return;
                }
                else if(match("variable"))
                {
                    if(match("named"))
                    {
                        return;
                    }
                    else if(match("called"))
                    {
                        return;
                    }
                    return;
                }
                else
                {
                    throw new SyntaxException("Phrase incorrect.",linenumber);
                }
            }
            else if(match("box"))
            {
                if(match("named")) {
                    return;
                }
                else if(match("called")) {
                    return;
                }
                return;
            }
            else if(match("variable"))
            {
                if(match("named"))
                {
                    return;
                }
                else if(match("called"))
                {
                    return;
                }
                return;
            }
        }
    }
    
    
    private void valuePhrase() throws Exception
     {
         if(token!=null) 
         {
             if(match("the")) 
             {
                 if(match("value")) 
                 {
                     if(match("of")) 
                     {
                         if(match("the")) 
                         {
                             if(match("box")) 
                             {
                                 if(match("named")) 
                                 {
                                     return;
                                 }
                                 else if(match("called")) 
                                 {
                                     return;
                                 }
                                 return;
                             }
                             else if(match("variable")) 
                             {
                                 if(match("named")) 
                                 {
                                     return;
                                 }
                                 else if(match("called")) 
                                 {
                                     return;
                                 }
                                 return;
                             }
                         }
                         return;
                     }
                     else 
                     {
                         throw new SyntaxException("Expected word \"of\"",linenumber);
                     }
                 }
                 else if(match("box")) 
                 {
                     if(match("named")) 
                     {
                         return;
                     }
                     else if(match("called")) 
                     {
                         return;
                     }
                     return;
                 }
                 else if(match("variable")) 
                 {
                     if(match("named")) 
                     {
                         return;
                     }
                     else if(match("called")) 
                     {
                         return;
                     }
                     return;
                 }
                 else if(match("number")) 
                 {
                     return;
                 }
                 else 
                 {
                     throw new SyntaxException("Phrase incorrect.",linenumber);
                 }
             }
             else if(match("value")) 
             {
                 if(match("of")) 
                 {
                     if(match("the")) 
                     {
                         if(match("box")) 
                         {
                             if(match("named")) 
                             {
                                 return;
                             }
                             else if(match("called")) 
                             {
                                 return;
                             }
                             return;
                         }
                         else if(match("variable")) 
                         {
                             if(match("named")) 
                             {
                                 return;
                             }
                             else if(match("called")) 
                             {
                                 return;
                             }
                             return;
                         }
                     }
                     return;
                 }
                 else 
                 {
                     throw new SyntaxException("Expected word \"of\"",linenumber);
                 }
             }
             else if(match("a")) 
             {
                 return;
             }
         }
    }
    
    private void transferPhrase() throws Exception
    {
        if(match("in"))
        {
        }
        else if(match("into"))
        {
        }
        else
        {
            throw new SyntaxException("Missing word \"in\" or \"into\".",linenumber);
        }
    }
    
    private void extendedTransferPhrase() throws Exception
    {
        if(match("and"))
        {
            if(match("place"))
            {
                if(match("it"))
                {
                }
            }
            else if(match("put"))
            {
                if(match("it"))
                {
                }
            }
            else
            {
                throw new SyntaxException("Missing word \"place\" or \"put\".",linenumber);
            }
        }
        transferPhrase();
    }
    
    
    private void mathConjunctionPhrase(int math) throws Exception
    {
        if(math==0)
        {
            return;
        }
        else if(math==1)
        {
            if(match("and"))
            {
                return;
            }
            if(match("plus"))
            {
                return;
            }
            else
            {
                throw new SyntaxException("Missing word \"and\" or \"plus\".",linenumber);
            }
        }
        else if(math==2)
        {
            if(match("and"))
            {
                return;
            }
            if(match("less"))
            {
                return;
            }
            if(match("minus"))
            {
                return;
            }
            else
            {
                throw new SyntaxException("Missing word \"and\", \"less\", or \"minus\".",linenumber);
            }
        }
        else if (math==3)
        {
            if(match("and"))
            {
                return;
            }
            if(match("by"))
            {
                return;
            }
            else
            {
                throw new SyntaxException("Missing word \"and\" or \"by\".",linenumber);
            }
        }
        else if(math==4)
        {
            if(match("divided"))
            {
                if(match("by"))
                {
                    return;
                }
                else
                {
                    throw new SyntaxException("Missing word \"by\".",linenumber);
                }
            }
            else
            {
                throw new SyntaxException("Missing words \"divided by\".",linenumber);
            }
        }
        else if(math==5)
        {
            mathConjunctionPhrase(4);
            return;
        }
    }
    
    private int equalPhrase() throws Exception
    {
        if(match("or"))
        {
            if(match("equal"))
            {
                if(match("to"))
                {
                    return 10;
                }
                else
                {
                    throw new SyntaxException("Missing \"to\"",linenumber);
                }
            }
            else
            {
                throw new SyntaxException("Missing \"equal\"",linenumber);
            }
        }
        else
        {
            return 0;
        }
    }
    
    private int relationPhrase() throws Exception
    {
        if(!match("is"))
        {
            if(match("equals"))
            {
                return 3;
            }
            else if(match("does"))
            {
                if(match("not"))
                {
                    if(match("equal"))
                    {
                        return 8;
                    }
                    else
                    {
                        throw new SyntaxException("Expected \"equals\"",linenumber);
                    }
                }
                else
                {
                    throw new SyntaxException("Expected \"not\"",linenumber);
                }
            }
            else
            {
                throw new SyntaxException("Expected relational phrase",linenumber);
            }
        }
        else
        {
            if(match("less"))
            {
                if(match("than"))
                {
                    return 1+equalPhrase();
                }
                else
                {
                    throw new SyntaxException("Missing \"than\".",linenumber);
                }
            }
            else if (match("greater"))
            {
                if(match("than"))
                {
                    return 2+equalPhrase();
                }
                else
                {
                    throw new SyntaxException("Missing \"than\".",linenumber);
                }
            }
            else if(match("equal"))
            {
                if(match("to"))
                {
                    return 3;
                }
                else
                {
                    throw new SyntaxException("Missing \"to\"",linenumber);
                }
            }
            else if(match("not"))
            {
                if(match("less"))
                {
                    if(match("than"))
                    {
                        return 6+equalPhrase();
                    }
                    else
                    {
                        throw new SyntaxException("Missing \"than\".",linenumber);
                    }
                }
                else if (match("greater"))
                {
                    if(match("than"))
                    {
                        return 7+equalPhrase();
                    }
                    else
                    {
                        throw new SyntaxException("Missing \"than\".",linenumber);
                    }
                }
                else if(match("equal"))
                {
                    if(match("to"))
                    {
                        return 8;
                    }
                    else
                    {
                        throw new SyntaxException("Missing \"to\"",linenumber);
                    }
                }
            }
            else
            {
                throw new SyntaxException("Expected relational phrase",linenumber);
            }
        }
        throw new SyntaxException("Expected relational phrase",linenumber);
    }
    
    private Command putCommand() throws Exception
    {
        PutCommand tmp=new PutCommand(linenumber);
        
        Value from=null;
        Value to=null;
        
        int math=mathPhrase();  //0=none, 1=add, 2=sub, 3=mul, 4=div, 5=mod
        valuePhrase();
        
        if(token!=null)
        {
            try
            {
                int tmpvalue=Integer.parseInt(token);
                from=new IntegerValue(tmpvalue+"");
                tmp.addParameter(from);
                getToken();
            }
            catch(NumberFormatException e)
            {
                boolean valid=checkReservedWord();
                
                if(valid==false)
                {
                    from=new VariableValue(token,prog.getVariableList());
                    tmp.addParameter(from);
                    getToken();
                }
                else
                {
                    throw new RuntimeException("Variable does not exist.",linenumber);
                }
            }
            
            if(math>0)
            {
                mathConjunctionPhrase(math);
                
                if(token!=null)
                {
                    try
                    {
                        int tmpvalue=Integer.parseInt(token);
                        from=new IntegerValue(tmpvalue+"");
                        tmp.addParameter(from);
                        getToken();
                    }
                    catch(NumberFormatException e)
                    {
                        boolean valid=checkReservedWord();
                        
                        if(valid)
                        {
                            from=new VariableValue(token,prog.getVariableList());
                            tmp.addParameter(from);
                            getToken();
                        }
                        else
                        {
                            throw new SyntaxException("Reserved word.",linenumber);
                        }
                    }
                }
                extendedTransferPhrase();
            }
            else
            {
                extendedTransferPhrase();
            }
            
            boxPhrase();
            
            boolean valid=checkReservedWord();
            
            if(valid==false)
            {
                to=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(to);
                getToken();
                
                if(token!=null)
                {
                    throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
                }
                else
                {
                    if(math>0)
                    {
                        Command alternate=null;
                        if(math==1)
                        {
                            alternate=new AddCommand(linenumber);
                        }
                        else if(math==2)
                        {
                            alternate=new SubtractCommand(linenumber);
                        }
                        else if(math==3)
                        {
                            alternate=new MultiplyCommand(linenumber);
                        }
                        else if(math==4)
                        {
                            alternate=new DivisionCommand(linenumber);
                        }
                        else if(math==5)
                        {
                            alternate=new RemainderCommand(linenumber);
                        }
                        Vector params=tmp.getParameters();
                        alternate.setParameters(params);
                        
                        return alternate;
                    }
                    return tmp;
                }
            }
            else
            {
                throw new SyntaxException("Reserved word.",linenumber);
            }
        }
        else
        {
            throw new SyntaxException("Expected more parameters.",linenumber);
        }
    }
    
    private Command addCommand() throws Exception
    {
        AddCommand tmp=new AddCommand(linenumber);
        
        Value from=null;
        Value to=null;
        
        valuePhrase();
        
        if(token!=null)
        {
            try
            {
                int tmpvalue=Integer.parseInt(token);
                from=new IntegerValue(tmpvalue+"");
                tmp.addParameter(from);
                getToken();
            }
            catch(NumberFormatException e)
            {
                boolean valid=checkReservedWord();
                
                if(valid==false)
                {
                    from=new VariableValue(token,prog.getVariableList());
                    tmp.addParameter(from);
                    getToken();
                }
                else
                {
                    throw new SyntaxException("Reserved word.",linenumber);
                }
            }
            
            if(!match("to"))
            {
                throw new SyntaxException("Missing word \"to\".",linenumber);
            }

            boxPhrase();
            
            if(token==null)
            {
                throw new SyntaxException("Not enough parameters.",linenumber);
            }
                
            boolean valid=checkReservedWord();

            if(valid==false)
            {
                from=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(from);
                to=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(to);
                getToken();
            }
            else
            {
                throw new SyntaxException("Reserved word.",linenumber);
            }
            
            if(token!=null)
            {
                throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
            }
            return tmp;
        }
        else
        {
            throw new SyntaxException("Not enough parameters.",linenumber);
        }
    }
    
    private Command subtractCommand() throws Exception
    {
        SubtractCommand tmp=new SubtractCommand(linenumber);
        
        Value from=null;
        Value from1=null;
        Value to=null;
        
        valuePhrase();
        
        if(token!=null)
        {
            try
            {
                int tmpvalue=Integer.parseInt(token);
                from=new IntegerValue(tmpvalue+"");
                getToken();
            }
            catch(NumberFormatException e)
            {
                boolean valid=checkReservedWord();
                
                if(valid==false)
                {
                    from=new VariableValue(token,prog.getVariableList());
                    getToken();
                }
                else
                {
                    throw new SyntaxException("Reserved word.",linenumber);
                }
            }
            
            if(!match("from"))
            {
                throw new SyntaxException("Missing word \"from\".",linenumber);
            }

            boxPhrase();
            
            if(token==null)
            {
                throw new SyntaxException("Not enough parameters.",linenumber);
            }
                
            boolean valid=checkReservedWord();

            if(valid==false)
            {
                from1=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(from1);
                tmp.addParameter(from);
                to=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(to);
                getToken();
            }
            else
            {
                throw new SyntaxException("Reserved word.",linenumber);
            }
            
            if(token!=null)
            {
                throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
            }
            return tmp;
        }
        else
        {
            throw new SyntaxException("Not enough parameters.",linenumber);
        }
    }
    
    private Command multiplyCommand() throws Exception
    {
        MultiplyCommand tmp=new MultiplyCommand(linenumber);
        
        Value from=null;
        Value to=null;
        
        valuePhrase();
        
        if(token!=null)
        {
            try
            {
                int tmpvalue=Integer.parseInt(token);
                from=new IntegerValue(tmpvalue+"");
                tmp.addParameter(from);
                getToken();
            }
            catch(NumberFormatException e)
            {
                boolean valid=checkReservedWord();
                
                if(valid==false)
                {
                    from=new VariableValue(token,prog.getVariableList());
                    tmp.addParameter(from);
                    getToken();
                }
                else
                {
                    throw new SyntaxException("Reserved word.",linenumber);
                }
            }
            
            if(!match("by"))
            {
                throw new SyntaxException("Missing word \"by\".",linenumber);
            }

            boxPhrase();
            
            if(token==null)
            {
                throw new SyntaxException("Not enough parameters.",linenumber);
            }
                
            boolean valid=checkReservedWord();

            if(valid==false)
            {
                from=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(from);
                to=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(to);
                getToken();
            }
            else
            {
                throw new SyntaxException("Reserved word.",linenumber);
            }
            
            if(token!=null)
            {
                throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
            }
            return tmp;
        }
        else
        {
            throw new SyntaxException("Not enough parameters.",linenumber);
        }
    }
    
    private Command divideCommand() throws Exception
    {
        DivisionCommand tmp=new DivisionCommand(linenumber);
        
        Value from=null;
        Value from1=null;
        Value to=null;
        
        valuePhrase();
        
        if(token!=null)
        {
            try
            {
                int tmpvalue=Integer.parseInt(token);
                from=new IntegerValue(tmpvalue+"");
                tmp.addParameter(from);
                getToken();
            }
            catch(NumberFormatException e)
            {
                boolean valid=checkReservedWord();
                
                if(valid==false)
                {
                    from=new VariableValue(token,prog.getVariableList());
                    tmp.addParameter(from);
                    getToken();
                }
                else
                {
                    throw new SyntaxException("Reserved word.",linenumber);
                }
            }
            
            if(!match("by"))
            {
                throw new SyntaxException("Missing word \"by\".",linenumber);
            }

            boxPhrase();
            
            if(token==null)
            {
                throw new SyntaxException("Not enough parameters.",linenumber);
            }
                
            boolean valid=checkReservedWord();

            if(valid==false)
            {
                from1=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(from1);
                tmp.addParameter(from);
                to=new VariableValue(token,prog.getVariableList());
                tmp.addParameter(to);
                getToken();
            }
            else
            {
                throw new SyntaxException("Reserved word.",linenumber);
            }
            
            if(token!=null)
            {
                throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
            }
            return tmp;
        }
        else
        {
            throw new SyntaxException("Not enough parameters.",linenumber);
        }
    } 

    private Command gotoCommand() throws Exception
    {
        GotoCommand tmp=new GotoCommand(linenumber);
        
        if(match("line"))
        {
            if(match("number"))
            {
            }
        }
        try
        {
            int number=Integer.parseInt(token);
            tmp.addParameter(token);
            getToken();
            
            if(token!=null)
            {
                throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
            }
            
            return tmp;
        }
        catch(NumberFormatException e)
        {
            throw new SyntaxException("Invalid line number or command format.",linenumber);
        }   
    }
    
    private Command stopCommand() throws Exception
    {
        StopCommand tmp=new StopCommand(linenumber);
        
        if(token!=null)
        {
            throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
        }
        
        return tmp;    
    }
    
    private Command ifCommand() throws Exception
    {
        IfCommand tmp=new IfCommand(linenumber);

        Value from=null;
        Value to=null;
        
        valuePhrase();
        
        if(token!=null)
        {
            try
            {
                int tmpvalue=Integer.parseInt(token);
                from=new IntegerValue(tmpvalue+"");
                tmp.addParameter(from);
                getToken();
            }
            catch(NumberFormatException e)
            {
                boolean valid=checkReservedWord();
                
                if(valid==false)
                {
                    from=new VariableValue(token,prog.getVariableList());
                    tmp.addParameter(from);
                    getToken();
                }
                else
                {
                    throw new SyntaxException("Reserved word.",linenumber);
                }
            }
            
            int type=relationPhrase();
            
            if(type<10)
            {
                if(type==1)
                {
                    tmp.addParameter("<");
                }
                else if(type==2)
                {
                    tmp.addParameter(">");
                }
                else if(type==3)
                {
                    tmp.addParameter("=");
                }
                else if(type==7)
                {
                    tmp.addParameter("<=");
                }
                else if(type==8)
                {
                    tmp.addParameter("!=");
                }
                else if(type==6)
                {
                    tmp.addParameter(">=");
                }
            }
            else
            {
                if(type==12)
                {
                    tmp.addParameter(">=");
                }
                else if(type==11)
                {
                    tmp.addParameter("<=");
                }
                else if(type==16)
                {
                    tmp.addParameter(">");
                }
                else if (type==17)
                {
                    tmp.addParameter("<");
                }
            }
            
            valuePhrase();
            
            if(token==null)
            {
                throw new SyntaxException("Not enough parameters.",linenumber);
            }
                
            try
            {
                int tmpvalue=Integer.parseInt(token);
                to=new IntegerValue(tmpvalue+"");
                tmp.addParameter(to);
                getToken();
            }
            catch(NumberFormatException e)
            {
                boolean valid=checkReservedWord();
                
                if(valid==false)
                {
                    to=new VariableValue(token,prog.getVariableList());
                    tmp.addParameter(to);
                    getToken();
                }
                else
                {
                    throw new SyntaxException("Reserved word.",linenumber);
                }
            }
            
            match("then");
            
            Vector thenClause=new Vector();
            
            while(token!=null)
            {
                thenClause.addElement(token);
                getToken();
            }
            Parser thenClauseParser=new Parser(thenClause,linenumber);
            thenClauseParser.setProgram(prog);
            Command thenClauseCommand=thenClauseParser.start();
            tmp.addParameter(thenClauseCommand);
            
            if(token!=null)
            {
                throw new SyntaxException("Too many parameters...extra parameter is "+token,linenumber);
            }
            
            return tmp;
        }
        else
        {
            throw new SyntaxException("Not enough parameters.",linenumber);
        }
    }
    
    private int loopPhrase() throws Exception
    {
        if(match("the"))
        {
            if(match("remaining"))
            {
                if(match("steps"))
                {
                    return -1;
                }
                else
                {
                    throw new SyntaxException("Expected \"steps\".",linenumber);
                }
            }
            else if(match("following"))
            {
                if(match("steps"))
                {
                    return -1;
                }
                else
                {
                    throw new SyntaxException("Expected \"steps\".",linenumber);
                }
            }
            else if (match("steps"))
            {
                if(match("below"))
                {
                    return -1;
                }
                else
                {
                    throw new SyntaxException("Expected \"below\".",linenumber);
                }
            }
            else if (match("next"))
            {
                try
                {
                    int tmp=Integer.parseInt(token);
                    getToken();
                    
                    if(match("steps"))
                    {
                        return tmp;
                    }
                    else
                    {
                        throw new SyntaxException("Expected \"steps\".",linenumber);
                    }
                }
                catch(NumberFormatException e)
                {
                    throw new SyntaxException("Expected a number.",linenumber);
                }
            }  
            else
            {
                throw new SyntaxException("Phrase incorrect",linenumber);
            }
        }
        else if (match("all"))
        {
            if(match("the"))
            {
                if(match("remaining"))
                {
                    if(match("steps"))
                    {
                        return -1;
                    }
                    else
                    {
                        throw new SyntaxException("Expected \"steps\".",linenumber);
                    }
                }
                else if(match("following"))
                {
                    if(match("steps"))
                    {
                        return -1;
                    }
                    else
                    {
                        throw new SyntaxException("Expected \"steps\".",linenumber);
                    }
                }
                else if (match("steps"))
                {
                    if(match("below"))
                    {
                        return -1;
                    }
                    else
                    {
                        throw new SyntaxException("Expected \"below\".",linenumber);
                    }
                }
            }
        }
        else
        {
            throw new SyntaxException("Phrase incorrect",linenumber);
        }
        throw new SyntaxException("Phrase incorrect",linenumber);
    }
    
    private Command repeatCommand() throws Exception
    {
        RepeatCommand tmp=new RepeatCommand(linenumber);
        
        if(token!=null)
        {
            String extent=loopPhrase()+"";
            tmp.addParameter(extent);
            
            try
            {
                int times=Integer.parseInt(token);
                tmp.addParameter(times+"");
                getToken();
                if(match("times"))
                {
                    return tmp;
                }
                else
                {
                    throw new SyntaxException("Missing \"times\".",linenumber);
                }
            }
            catch(NumberFormatException e)
            {
                if(match("until"))
                {
                    if(match("told"))
                    {
                        if(match("to"))
                        {
                            if(match("stop"))
                            {
                                return tmp;
                            }
                            else if(match("end"))
                            {
                                return tmp;
                            }
                            else
                            {
                                throw new SyntaxException("Phrase incorrect",linenumber);
                            }
                        }
                        else
                        {
                            throw new SyntaxException("Expected \"to\".",linenumber);
                        }
                    }
                    else if(match("stopped"))
                    {
                        return tmp;
                    }
                    else
                    {
                        Value from=null;
                        Value to=null;
                        
                        valuePhrase();
                        
                        if(token!=null)
                        {
                            try
                            {
                                int tmpvalue=Integer.parseInt(token);
                                from=new IntegerValue(tmpvalue+"");
                                tmp.addParameter(from);
                                getToken();
                            }
                            catch(NumberFormatException ex)
                            {
                                boolean valid=checkReservedWord();

                                if(valid==false)
                                {
                                    from=new VariableValue(token,prog.getVariableList());
                                    tmp.addParameter(from);
                                    getToken();
                                }
                                else
                                {
                                    throw new SyntaxException("Reserved word.",linenumber);
                                }
                            }

                            int type=relationPhrase();

                            if(type<10)
                            {
                                if(type==1)
                                {
                                    tmp.addParameter(">=");
                                }
                                else if(type==2)
                                {
                                    tmp.addParameter("<=");
                                }
                                else if(type==3)
                                {
                                    tmp.addParameter("!=");
                                }
                                else if(type==7)
                                {
                                    tmp.addParameter(">");
                                }
                                else if(type==8)
                                {
                                    tmp.addParameter("=");
                                }
                                else if(type==6)
                                {
                                    tmp.addParameter("<");
                                }
                            }
                            else
                            {
                                if(type==12)
                                {
                                    tmp.addParameter("<");
                                }
                                else if(type==11)
                                {
                                    tmp.addParameter(">");
                                }
                                else if(type==16)
                                {
                                    tmp.addParameter("<");
                                }
                                else if (type==17)
                                {
                                    tmp.addParameter(">");
                                }
                            }

                            valuePhrase();

                            if(token==null)
                            {
                                throw new SyntaxException("Not enough parameters.",linenumber);
                            }

                            try
                            {
                                int tmpvalue=Integer.parseInt(token);
                                to=new IntegerValue(tmpvalue+"");
                                tmp.addParameter(to);
                                getToken();
                            }
                            catch(NumberFormatException ex)
                            {
                                boolean valid=checkReservedWord();

                                if(valid==false)
                                {
                                    to=new VariableValue(token,prog.getVariableList());
                                    tmp.addParameter(to);
                                    getToken();
                                }
                                else
                                {
                                    throw new SyntaxException("Reserved word.",linenumber);
                                }
                            }
                            return tmp;
                        }
                        else
                        {
                            throw new SyntaxException("Not enough parameters.",linenumber);
                        }
                    }
                }
                else
                {
                    throw new SyntaxException("Expected \"until\".",linenumber);
                }
            }
        }   
        else
        {
            throw new SyntaxException("Not enough parameters.",linenumber);
        }
    }
}

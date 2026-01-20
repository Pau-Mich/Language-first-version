package tesis;

class Token1
{
    public Token1 previous;
    public boolean isOperator;
    public char operator;
    public String name;
    public double value;
    public int line,column;

    public Token1(int line_arg, int column_arg, String s)
    {
        line=line_arg;
        column=column_arg;
        isOperator=false;
        name=s;
        previous=null;
    }
    public Token1(int line_arg, int column_arg, Double num)
    {
        line=line_arg;
        column=column_arg;
        isOperator=false;
        value=num;
        previous=null;
    }

    public Token1 copy()
    {
        Token1 out=new Token1(line,column, name);

        out.isOperator=isOperator;
        out.operator=operator;
        out.name=name;
        out.value=value;

        return out;
    }

    @Override
    public String toString() {
        return "[" + line + ", " + column +", " + name + ", " + value + "]";
    }



}


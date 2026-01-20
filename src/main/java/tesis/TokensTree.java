package tesis;

import java.util.List;
import java.util.Scanner;
import static tesis.Lexer.imprimirTokens;

public class TokensTree {

    Token1 stackTokens;

    public TokensTree()
    {
        stackTokens=null;
    }

    void lexer(String input) {
        if (input == null || input.isEmpty()) {
            System.out.println("Error: La cadena de entrada está vacía o es nula");
            return;
        }

        int line = 1, column = 1;
        int i = 0, length = input.length();
        System.out.println("Longitud"+length);
        Token1 t;
        Token1 stackTokens = null;

            // Verifica solo el primer carácter
            char primerCaracter = input.charAt(i);
            if (primerCaracter == '(') {
                System.out.println("Caracter correcto: '(' encontrado en posición inicial");

                // Crea token para el paréntesis de apertura
                t = new Token1(line, column, input);
                t.previous = stackTokens;
                stackTokens = t;
            } else {
                System.out.println("Error: Se esperaba '(' al inicio pero se encontró: '" + primerCaracter + "'");
            }

    }

    void parser()
    {

    }


//    String print(Token node, int depth)
//    {
//        String out="";
//        if(node==null)
//            return out;
//        int i;
//
//        out+=print(node.left,depth+1);
//
//        for(i=0;i<depth;i++)
//            out+="\t";
//        out+=node.toString()+"\n";
//
//        out+=print(node.right,depth+1);
//
//        return(out);
//    }

//    public static TokensTree readString(String input)
//    {
//        TokensTree tree = new TokensTree();
//
////        tree.parser();
//
//        return tree;
//    }


    public static void main (String[] args)
    {
        String str;

        // Otros ejemplos
//        str="    " +
//                "(+    1 ( * 2 3) ) ";
//        str="1*(2+3)";
//        str="1+(2+3)+4*5+5+(2*3)";
//        str="i=1;n=5;r=0;(n)?(i=3+4;n=1*(2+3);a=1*(1+2*(1+2)))";


//        str="i=2;\nj=i*(1+i);\n(a)?\n(\n\ti=1;\n\tj=2\n)\n";

//        str=" ( suma A 23 45 (mul 3 4))   ";
//        str="(sum)";
        Scanner sc = new Scanner(System.in);
        System.out.println("CODE:");
        str = sc.nextLine ();

        Lexer lexer = new Lexer(str);
        List<Token> tokens = lexer.tokenize();

        System.out.println("Tokens generados:");
        imprimirTokens(tokens);
        

//        System.out.println("PARSER: tokens->tree");
//        System.out.println(tree.toString());
    }
}


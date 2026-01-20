package tesis;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== LEXER PARA LENGUAJE DE NOTACIÓN PREFIJA ===");
        System.out.println("Ejemplos válidos:");
        System.out.println("  (+ 5 6)");
        System.out.println("  (= a 2, 3, 4)");
        System.out.println("  (if (== a 1) (ret 'verdadero'))");
        System.out.println("  ('hola mundo' n)");
        System.out.println("\nIngrese código:");

        String code = scanner.nextLine();

        // Crear lexer y tokenizar
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();

        // Imprimir tokens
        Lexer.imprimirTokens(tokens);

        // Aquí continuarías con el parser
         Parser parser = new Parser(tokens);
         AstNode ast = parser.parse();

        scanner.close();
    }
}
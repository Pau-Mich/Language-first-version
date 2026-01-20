//package tesis;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class Lexer {
//    private String input;
//    private int pos;
//
//    public Lexer(String input) {
//        this.input = input;
//        this.pos = 0;
//    }
//
//    public List<Token> tokenize() {
//        List<Token> tokens = new ArrayList<>();
//        while (pos < input.length()) {
//            char c = input.charAt(pos);
//
//            if (Character.isWhitespace(c)) {
//                pos++;
//                continue;
//            }
//
//            if (c == '(') {
//                tokens.add(new Token(0, pos, "("));
//                pos++;
//            } else if (c == ')') {
//                tokens.add(new Token(0, pos, ")"));
//                pos++;
//            } else if ("+-*/=;if or and".indexOf(c) != -1) {
//                tokens.add(new Token(0, pos, String.valueOf(c)));
//                pos++;
//            } else if (Character.isDigit(c)) {
//                String number = readNumber();
//                tokens.add(new Token(0, pos, Double.parseDouble(number)));
//            } else if (Character.isLetter(c)) {
//                String name = readIdentifier();
//                tokens.add(new Token(0, pos, name));
//            } else {
//                throw new RuntimeException("Carácter inválido: " + c);
//            }
//        }
//        return tokens;
//    }
//
//    private String readNumber() {
//        int start = pos;
//        while (pos < input.length() &&
//                (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
//            pos++;
//        }
//        return input.substring(start, pos);
//    }
//
//    private String readIdentifier() {
//        int start = pos;
//        while (pos < input.length() &&
//                (Character.isLetterOrDigit(input.charAt(pos)))) {
//            pos++;
//        }
//        return input.substring(start, pos);
//    }
//    public static void imprimirTokens(List<Token> tokens) {
//        for (Token t : tokens) {
//            System.out.println(t);
//        }
//    }
//
//
//}
package tesis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lexer {
    private final String source;
    private final List<Token> tokens = new ArrayList<>();

    private int start = 0;
    private int current = 0;
    private int line = 1;
    private int column = 1;

    // Mapa de palabras reservadas
    private static final Map<String, TokenType> keywords;

    static {
        keywords = new HashMap<>();
        keywords.put("mod", TokenType.MOD);
        keywords.put("len", TokenType.LENGTH);
        keywords.put("if", TokenType.IF);
        keywords.put("ife", TokenType.IFELSE);
        keywords.put("w", TokenType.WHILE);
        keywords.put("ret", TokenType.RETURN);
        keywords.put("or", TokenType.OR);
        keywords.put("an", TokenType.AND);
        keywords.put("I", TokenType.INDEX);
    }

    public Lexer(String source) {
        this.source = source;
    }

    public List<Token> tokenize() {
        while (!isAtEnd()) {
            start = current;
            scanToken();
        }

        // Añadir token EOF
        tokens.add(new Token(TokenType.EOF, "", null, line, column));
        return tokens;
    }

    private void scanToken() {
        char c = advance();

        switch (c) {
            // Símbolos individuales
            case '(': addToken(TokenType.LPAREN); break;
            case ')': addToken(TokenType.RPAREN); break;
            case ',': addToken(TokenType.COMMA); break;
            case ';': addToken(TokenType.SEMICOLON); break;

            // Operadores que pueden ser de uno o dos caracteres
            case '+':
                if (match('+')) {
                    addToken(TokenType.INCREMENT);
                } else if (match('=')) {
                    addToken(TokenType.PLUS_EQUAL);
                } else {
                    addToken(TokenType.PLUS);
                }
                break;

            case '-':
                if (match('-')) {
                    addToken(TokenType.DECREMENT);
                } else if (match('=')) {
                    addToken(TokenType.MINUS_EQUAL);
                } else if (match('>')) {
                    addToken(TokenType.ASSIGN_ARROW);
                } else {
                    addToken(TokenType.MINUS);
                }
                break;

            case '*': addToken(TokenType.MULTIPLY); break;
            case '/': addToken(TokenType.DIVIDE); break;
            case '^': addToken(TokenType.POWER); break;
            case '<': addToken(match('=') ? TokenType.LESS_EQUAL : TokenType.LESS); break;
            case '>': addToken(match('=') ? TokenType.GREATER_EQUAL : TokenType.GREATER); break;
            case '=': addToken(match('=') ? TokenType.EQUAL : TokenType.ASSIGN_ARROW); break;
            case '!':
                if (match('=')) {
                    addToken(TokenType.NOT_EQUAL);
                } else {
                    error("Se esperaba '=' después de '!'");
                }
                break;

            // Cadenas de texto
            case '\'': string(); break;

            // Espacios en blanco
            case ' ':
            case '\t':
            case '\r':
                // Ignorar
                break;

            case '\n':
                line++;
                column = 1;
                break;

            // Números
            default:
                if (isDigit(c) || c == '.') {
                    number();
                } else if (isAlpha(c)) {
                    identifier();
                } else {
                    error("Carácter inesperado: '" + c + "'");
                }
                break;
        }
    }

    private void identifier() {
        while (isAlphaNumeric(peek())) advance();

        String text = source.substring(start, current);
        TokenType type = keywords.get(text);

        if (type == null) {
            // Verificar si es variable (minúscula) o función (mayúscula)
            if (text.length() == 1) {
                char firstChar = text.charAt(0);
                if (firstChar >= 'a' && firstChar <= 'z') {
                    type = TokenType.VARIABLE;
                } else if (firstChar >= 'A' && firstChar <= 'Z') {
                    type = TokenType.FUNCTION;
                } else {
                    type = TokenType.VARIABLE; // Por defecto
                }
            } else {
                type = TokenType.VARIABLE; // Identificador largo
            }
        }

        addToken(type);
    }

    private void number() {
        boolean hasDecimal = false;

        while (isDigit(peek()) || (!hasDecimal && peek() == '.' && isDigit(peekNext()))) {
            if (peek() == '.') hasDecimal = true;
            advance();
        }

        String numberText = source.substring(start, current);
        double value = Double.parseDouble(numberText);
        addToken(TokenType.NUMBER, value);
    }

    private void string() {
        while (peek() != '\'' && !isAtEnd()) {
            if (peek() == '\n') {
                line++;
                column = 1;
            }
            advance();
        }

        if (isAtEnd()) {
            error("Cadena sin cerrar");
            return;
        }

        // Consumir la comilla final
        advance();

        // Extraer el valor sin las comillas
        String value = source.substring(start + 1, current - 1);
        addToken(TokenType.STRING, value);
    }

    // Métodos auxiliares
    private char advance() {
        current++;
        column++;
        return source.charAt(current - 1);
    }

    private boolean match(char expected) {
        if (isAtEnd()) return false;
        if (source.charAt(current) != expected) return false;

        current++;
        column++;
        return true;
    }

    private char peek() {
        if (isAtEnd()) return '\0';
        return source.charAt(current);
    }

    private char peekNext() {
        if (current + 1 >= source.length()) return '\0';
        return source.charAt(current + 1);
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean isAlpha(char c) {
        return (c >= 'a' && c <= 'z') ||
                (c >= 'A' && c <= 'Z') ||
                c == '_';
    }

    private boolean isAlphaNumeric(char c) {
        return isAlpha(c) || isDigit(c);
    }

    private boolean isAtEnd() {
        return current >= source.length();
    }

    private void addToken(TokenType type) {
        addToken(type, null);
    }

    private void addToken(TokenType type, Object literal) {
        String text = source.substring(start, current);
        tokens.add(new Token(type, text, literal, line, column - text.length()));
    }

    private void error(String message) {
        System.err.printf("Error léxico en línea %d, columna %d: %s\n", line, column, message);
    }

    // Método para imprimir tokens (puedes moverlo a otra clase si prefieres)
    public static void imprimirTokens(List<Token> tokens) {
        System.out.println("\n=== TOKENS ENCONTRADOS ===");
        for (Token token : tokens) {
            System.out.println(token);
        }
        System.out.println("=========================\n");
    }
}
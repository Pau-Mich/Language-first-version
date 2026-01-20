package tesis;

public class Token {
    private final TokenType type;
//    campo final que almacena el tipo de token (NUMBER, PLUS, VARIABLE)
    private final String  lexeme;
//    campo que almacena la secuencia de carácteres original del token ("123", "+")
    private final Object literal;
//    almacena valor literal del token si tiene uno (123.0 para los números, "hola" para strings)
    private final int line;
//    almacena el número de línea donde se encontró el token en el código fuente
    private final int column;
//    almacena el número de columna donde, comenzó el token en el código fuente

//    constructor de la clase Token que inicializa todos los campos
    public Token(TokenType type, String lexeme, Object literal, int line, int column) {
        this.type = type;
        this.lexeme = lexeme;
        this.literal = literal;
        this.line = line;
        this.column = column;
    }

//    getters

    public TokenType getType() {
        return type;
    }

    public String getLexeme() {
        return lexeme;
    }

    public Object getLiteral() {
        return literal;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

//    sobrescribe el método toString() para proporcionar una representación legible del token

    @Override
    public String toString() {
        String literalStr = "";
        if (literal != null) {

//            Si el token es de tipo NUMBER, se formatea el valor double con un decimal
            if(type==TokenType.NUMBER) {
                literalStr = String.format(" (value: %.1f)", ((Double)literal));
            }
//            si el token es de tipo STRING, formatea el valor entre comillas
            else if(type==TokenType.STRING) {
                literalStr = String.format(" (value: %s)", literal);
            }
//            ,mas tipos de tokens con valor literal
        }
        return String.format("[Line %d, Col %d] %s: '%s'%s",
                line,column,type, lexeme, literalStr);
        // Ejemplo de salida: "[Line 1, Col 5] NUMBER: '123' (value: 123.0)"
        // Ejemplo de salida: "[Line 2, Col 1] PLUS: '+'"
        // Ejemplo de salida: "[Line 3, Col 7] VARIABLE: 'x'"
    }
}

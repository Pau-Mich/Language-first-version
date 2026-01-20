package tesis;

public enum TokenType {

    /*
    La clase enum en Java sirve para definir un conjunto de constantes con nombre,
    actuando como un tipo de datos especial que permite que una variable tome solo
    valores predefinidos y fijos, lo que mejora la legibilidad, mantenibilidad y seguridad del código.
    */
    LPAREN("("),
    RPAREN(")"),
    SEMICOLON(";"),
    COMMA(","),

//    OPERADORES ARITMÉTICOS
    PLUS ("+"),
    MINUS("-"),
    MULTIPLY("*"),
    DIVIDE("/"),
    MOD("mod"),
    POWER("^"),

//    OPERADORES DE ASIGNACIÓN
    ASSIGN_ARROW("<-"),
    PLUS_EQUAL("+="),
    MINUS_EQUAL("-="),
    INCREMENT ("++"),
    DECREMENT("--"),

//    OPERADORES DE COMPARACIÓN
    EQUAL("=="),
    NOT_EQUAL("!="),
    LESS("<"),
    GREATER(">"),
    LESS_EQUAL("<="),
    GREATER_EQUAL(">="),

//    OPERADORES LÓGICOS
    OR("or"),
    AND("and"),

//    PALABRAS CLAVE
    IF("if"),
    IFELSE("ife"),
    WHILE("w"),
    LENGTH("len"),
    RETURN("ret"),
    INDEX("i"),

//    TIPOS DE DATOS

    NUMBER,
    VARIABLE,
    FUNCTION,
    STRING,

//    FIN DE ARCHIVO
    EOF;

    private final String text;
    TokenType(){
        this.text = null;
//        constructor vacio
    }
    TokenType(String text){
        this.text = text;
    }
//    constructor con cadena de entrada
    public String getText() {
        return text;
    }
//    retorna lo que contiene text
    }

package tesis;

public abstract class AstNode {
    public abstract <R> R accept(Visitor<R> visitor);

    public interface Visitor<R> {
        R visitBinaryExpr(Binary expr);
        R visitLiteralExpr(Literal expr);
//        R visitVariableExpr(Variable expr);
//        R visitFunctionCallExpr(FunctionCall expr);

    }
}

// Ejemplo de nodos específicos
class Binary extends AstNode {
    final Token operator;
    final AstNode left;
    final AstNode right;

    Binary(Token operator, AstNode left, AstNode right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.visitBinaryExpr(this);
    }
}

class Literal extends AstNode {
    final Object value;

    Literal(Object value) {
        this.value = value;
    }

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.visitLiteralExpr(this);
    }
}
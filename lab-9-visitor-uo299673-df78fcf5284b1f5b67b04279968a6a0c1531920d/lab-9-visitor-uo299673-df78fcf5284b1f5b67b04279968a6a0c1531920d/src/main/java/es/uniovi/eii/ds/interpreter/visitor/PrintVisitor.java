package es.uniovi.eii.ds.interpreter.visitor;

import es.uniovi.eii.ds.interpreter.ast.*;

public class PrintVisitor implements Visitor {

    @Override
    public Object visit(Program program, Object param) {
        for (Statement statement : program.statements) {
            statement.accept(this, param);
        }
        return null;
    }

    @Override
    public Object visit(Assignment assignment, Object param) {
        assignment.variable.accept(this, param);
        System.out.print(" = ");
        assignment.expression.accept(this, param);
        System.out.println(";");
        return null;
    }

    @Override
    public Object visit(Print print, Object param) {
        System.out.print("print ");
        print.expression.accept(this, param);
        System.out.println(";");
        return null;
    }

    @Override
    public Object visit(Read read, Object param) {
        System.out.print("read ");
        read.variable.accept(this, param);
        System.out.println(";");
        return null;
    }

    @Override
    public Object visit(Sum sum, Object param) {
        sum.left.accept(this, param);
        System.out.print(" + ");
        sum.right.accept(this, param);
        return null;
    }

    @Override
    public Object visit(Product product, Object param) {
        product.left.accept(this, param);
        System.out.print(" * ");
        product.right.accept(this, param);
        return null;
    }

    @Override
    public Object visit(Division division, Object param) {
        division.left.accept(this, param);
        System.out.print(" / ");
        division.right.accept(this, param);
        return null;
    }

    @Override
    public Object visit(Variable variable, Object param) {
        System.out.print(variable.name);
        return null;
    }

    @Override
    public Object visit(IntegerLiteral number, Object param) {
        System.out.print(number.value);
        return null;
    }

    
}
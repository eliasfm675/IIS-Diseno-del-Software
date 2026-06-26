package es.uniovi.eii.ds.interpreter.visitor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;

import es.uniovi.eii.ds.interpreter.ast.Assignment;
import es.uniovi.eii.ds.interpreter.ast.Division;
import es.uniovi.eii.ds.interpreter.ast.IntegerLiteral;
import es.uniovi.eii.ds.interpreter.ast.Print;
import es.uniovi.eii.ds.interpreter.ast.Product;
import es.uniovi.eii.ds.interpreter.ast.Program;
import es.uniovi.eii.ds.interpreter.ast.Read;
import es.uniovi.eii.ds.interpreter.ast.Sum;
import es.uniovi.eii.ds.interpreter.ast.Variable;

public class InterpretVisitor implements Visitor {
	private Map<String, Integer> map = new HashMap<String, Integer>();
	private BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
	@Override
	public Object visit(Assignment assignment, Object param) {
		String nameString = assignment.variable.name;
		Integer value = (Integer) assignment.expression.accept(this, param);
		map.put(nameString, value);
		return null;
	}

	@Override
	public Object visit(Division division, Object param) {
		Integer a = (Integer) division.left.accept(this, param);
		Integer b = (Integer) division.right.accept(this, param);
		return a / b;

	}

	@Override
	public Object visit(IntegerLiteral integerLiteral, Object param) {
		return Integer.parseInt(integerLiteral.value);
	}

	@Override
	public Object visit(Print print, Object param) {
		Integer value = (Integer) print.expression.accept(this, param);
		System.out.println(value);
		return null;
	}

	@Override
	public Object visit(Product product, Object param) {
		Integer a = (Integer) product.left.accept(this, param);
		Integer b = (Integer) product.right.accept(this, param);
		return a * b;
	}

	@Override
	public Object visit(Program program, Object param) {
		program.statements.stream().forEach(s -> s.accept(this, param));
		return null;
	}

	@Override
	public Object visit(Read read, Object param) {
		String name = read.variable.name;
		System.out.print("Enter value for " + name + ": ");

        try {
            String line = reader.readLine();
            int value = Integer.parseInt(line.trim());
            map.put(name, value);
            return null;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
	}

	@Override
	public Object visit(Sum sum, Object param) {
		Integer a = (Integer) sum.left.accept(this, param);
		Integer b = (Integer) sum.right.accept(this, param);
		return a + b;
	}

	@Override
	public Object visit(Variable variable, Object param) {
		 if (!map.containsKey(variable.name))
	            throw new RuntimeException("Variable '" + variable.name + "' not defined.");
	        return map.get(variable.name);
	}

}

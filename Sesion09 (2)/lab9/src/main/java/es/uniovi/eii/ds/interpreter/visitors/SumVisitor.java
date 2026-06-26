package es.uniovi.eii.ds.interpreter.visitors;

import es.uniovi.eii.ds.interpreter.ast.Assignment;
import es.uniovi.eii.ds.interpreter.ast.Division;
import es.uniovi.eii.ds.interpreter.ast.IntegerLiteral;
import es.uniovi.eii.ds.interpreter.ast.Print;
import es.uniovi.eii.ds.interpreter.ast.Product;
import es.uniovi.eii.ds.interpreter.ast.Program;
import es.uniovi.eii.ds.interpreter.ast.Read;
import es.uniovi.eii.ds.interpreter.ast.Sum;
import es.uniovi.eii.ds.interpreter.ast.Variable;

public class SumVisitor implements Visitor{

	public SumVisitor() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public Object visit(Program program, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(Print print, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(Read read, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(Sum sum, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(Variable variable, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(Product product, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(IntegerLiteral integerLiteral, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(Division division, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object visit(Assignment assignment, Object param) {
		// TODO Auto-generated method stub
		return null;
	}

}

package es.uniovi.eii.ds.interpreter.ast;

import es.uniovi.eii.ds.interpreter.visitor.Visitor;

public class Variable implements Expression {
	
	public String name;

	public Variable(String name) {
		this.name = name;
	}

	@Override
	public Object accept(Visitor visitor, Object param) {
		 return visitor.visit(this, param);
		
	}
}

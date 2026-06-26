package es.uniovi.eii.ds.interpreter.ast;

import es.uniovi.eii.ds.interpreter.visitor.Visitor;

public interface Node {
	public Object accept(Visitor visitor, Object param);
}

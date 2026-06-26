package es.uniovi.eii.ds.interpreter.ast;

import es.uniovi.eii.ds.interpreter.visitors.Visitor;

public interface Node {
	Object accept(Visitor visitor, Object param);
}

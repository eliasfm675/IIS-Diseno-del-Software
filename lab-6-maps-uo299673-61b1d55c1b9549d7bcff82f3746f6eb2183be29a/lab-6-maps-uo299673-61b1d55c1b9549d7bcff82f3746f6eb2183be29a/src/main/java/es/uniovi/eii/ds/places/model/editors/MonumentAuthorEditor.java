package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Monument;

public class MonumentAuthorEditor implements FieldEditor {

	private Monument monument;
	public MonumentAuthorEditor(Monument monument) {
		this.monument = monument;
	}
	@Override
	public void setAttribute(String atribute) {
		this.monument.setAuthor(atribute);

	}
	@Override
	public String getFieldName() {
		return "Author";
	}
	@Override
	public String getFieldValue() {
		return this.monument.author();
	}
	

}

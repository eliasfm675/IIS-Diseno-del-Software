package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Monument;

public class MonumentNameEditor implements FieldEditor {

	private Monument monument;
	public MonumentNameEditor(Monument monument) {
		this.monument = monument;
	}
	@Override
	public void setAttribute(String atribute) {
		this.monument.setName(atribute);

	}
	@Override
	public String getFieldName() {
		return "Name";
	}
	@Override
	public String getFieldValue() {
		return this.monument.name();
	}
	

}

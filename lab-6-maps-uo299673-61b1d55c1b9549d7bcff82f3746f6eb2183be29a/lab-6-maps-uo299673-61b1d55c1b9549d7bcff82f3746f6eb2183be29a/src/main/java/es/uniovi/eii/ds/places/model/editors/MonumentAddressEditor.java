package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Monument;

public class MonumentAddressEditor implements FieldEditor {

	private Monument monument;
	public MonumentAddressEditor(Monument monument) {
		this.monument = monument;
	}
	@Override
	public void setAttribute(String atribute) {
		this.monument.setAddress(atribute);

	}
	@Override
	public String getFieldName() {
		return "Address";
	}
	@Override
	public String getFieldValue() {
		return this.monument.address();
	}
	

}

package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Monument;
import es.uniovi.eii.ds.places.model.Photo;

public class PhotoUserEditor implements FieldEditor {

	private Photo photo;
	public PhotoUserEditor(Photo photo) {
		this.photo = photo;
	}
	@Override
	public void setAttribute(String atribute) {
		this.photo.setUser(atribute);

	}
	@Override
	public String getFieldName() {
		return "User";
	}
	@Override
	public String getFieldValue() {
		return this.photo.user();
	}
	

}

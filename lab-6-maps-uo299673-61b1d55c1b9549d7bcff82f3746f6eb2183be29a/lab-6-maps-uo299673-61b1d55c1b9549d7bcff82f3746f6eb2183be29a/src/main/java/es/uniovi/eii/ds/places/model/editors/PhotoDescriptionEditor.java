package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Monument;
import es.uniovi.eii.ds.places.model.Photo;

public class PhotoDescriptionEditor implements FieldEditor {

	private Photo photo;
	public PhotoDescriptionEditor(Photo photo) {
		this.photo = photo;
	}
	@Override
	public void setAttribute(String atribute) {
		this.photo.setDescription(atribute);

	}
	@Override
	public String getFieldName() {
		return "Description";
	}
	@Override
	public String getFieldValue() {
		return this.photo.description();
	}
	

}

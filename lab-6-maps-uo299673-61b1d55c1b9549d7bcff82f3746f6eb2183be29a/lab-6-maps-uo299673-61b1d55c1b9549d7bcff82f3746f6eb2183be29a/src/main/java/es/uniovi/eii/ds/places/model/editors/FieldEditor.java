package es.uniovi.eii.ds.places.model.editors;

public interface FieldEditor {
	
	public void setAttribute(String atribute);
	public String getFieldName();
	public String getFieldValue();
}

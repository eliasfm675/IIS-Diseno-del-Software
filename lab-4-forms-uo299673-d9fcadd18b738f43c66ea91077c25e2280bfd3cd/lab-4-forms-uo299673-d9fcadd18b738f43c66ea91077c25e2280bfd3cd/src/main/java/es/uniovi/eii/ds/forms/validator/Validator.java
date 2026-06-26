package es.uniovi.eii.ds.forms.validator;

public interface Validator {
	public boolean validate(String value);
	public void printErrorMessage();
}

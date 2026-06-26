package es.uniovi.eii.ds.forms.validator;

public class EqualLength implements Validator {
	public int length;
	public EqualLength(int length) {
		this.length = length;
	}
	@Override
	public boolean validate(String value) {
		if(value.length() == length) {
			return true;
		}else {
			printErrorMessage();
			return false;
		}
	}

	@Override
	public void printErrorMessage() {
		System.out.println("Please enter a value with length equal to " + length + ".");

	}

}

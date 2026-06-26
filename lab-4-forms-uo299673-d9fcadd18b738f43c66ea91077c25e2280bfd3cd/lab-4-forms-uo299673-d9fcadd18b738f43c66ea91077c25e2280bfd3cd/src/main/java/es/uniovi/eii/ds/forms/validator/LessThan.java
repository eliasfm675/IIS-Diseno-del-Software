package es.uniovi.eii.ds.forms.validator;

public class LessThan implements Validator {
	private int threshold;
	public LessThan(int threshold) {
		this.threshold = threshold;
	}
	@Override
	public boolean validate(String value) {
		if(value.length() < threshold) {
			return true;
		}else {
			printErrorMessage();
			return false;
		}
	}

	@Override
	public void printErrorMessage() {
		System.out.println("Please enter a value with length less than " + threshold + ".");

	}

}

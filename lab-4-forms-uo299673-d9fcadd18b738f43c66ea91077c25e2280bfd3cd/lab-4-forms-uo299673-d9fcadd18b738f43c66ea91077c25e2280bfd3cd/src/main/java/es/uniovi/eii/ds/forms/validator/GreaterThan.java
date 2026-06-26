package es.uniovi.eii.ds.forms.validator;

public class GreaterThan implements Validator {
	private int threshold;
	public GreaterThan(int threshold) {
		this.threshold = threshold;
		
	}
	@Override
	public boolean validate(String value) {
		if(Integer.parseInt(value) > threshold) {
			return true;
		}else {
			printErrorMessage();
			return false;
		}
	}

	@Override
	public void printErrorMessage() {
		System.out.println("Please enter a value with length greater than " + threshold + ".");

	}

}

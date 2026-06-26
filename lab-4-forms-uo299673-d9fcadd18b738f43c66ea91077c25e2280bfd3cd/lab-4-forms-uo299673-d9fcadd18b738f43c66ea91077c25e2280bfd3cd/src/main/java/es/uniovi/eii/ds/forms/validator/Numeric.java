package es.uniovi.eii.ds.forms.validator;

public class Numeric implements Validator {

	@Override
	public boolean validate(String value) {
		for (char ch : value.toCharArray()) {
			if (!Character.isDigit(ch)) {
				printErrorMessage();
				return false;
			}
		}
		return true;
	}

	@Override
	public void printErrorMessage() {
		System.out.println("Please enter digits only.");
		
	}

}

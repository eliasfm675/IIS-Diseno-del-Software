package es.uniovi.eii.ds.forms.validator;

public class Text implements Validator {

	@Override
	public boolean validate(String value) {
		for (char ch : value.toCharArray()) {
			if (!Character.isLetter(ch)) {
				printErrorMessage();
				return false;
			}
		}
		return true;
	}

	@Override
	public void printErrorMessage() {
		System.out.println("Please enter letters only.");
		
	}

}

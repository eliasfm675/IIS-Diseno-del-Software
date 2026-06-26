package es.uniovi.eii.ds.forms.validator;

public class Choice implements Validator {
	private String[] options;
	public Choice(String... options) {
		this.options = options;
	}

	@Override
	public boolean validate(String value) {
		for (String each : options) {
			if (value.equalsIgnoreCase(each)) {
				printErrorMessage();
				return true;
			}
		}
		return false;
	}
	private String formatOptions() {
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < options.length; i++) {
			result.append(options[i]);
			if (i < options.length - 2) {
				result.append(", ");
			} else if (i == options.length - 2) {
				result.append(" or ");
			}
		}
		return result.toString();
	}

	@Override
	public void printErrorMessage() {
		System.out.println("Please enter one of the following options: " + formatOptions() + ". ");

		
	}

}

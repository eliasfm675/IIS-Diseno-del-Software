package es.uniovi.eii.ds.forms.validator;

import java.util.List;

public class Or implements Validator {
	private List<Validator> validators;
	public Or(Validator...validators ) {
		this.validators = List.of(validators);
	}
	@Override
	public boolean validate(String value) {
		Validator lastValidator = null;
		for(Validator v: validators) {
			if(v.validate(value)) {
				return true;
			}else {
				lastValidator = v;
			}
		}
		lastValidator.printErrorMessage();
		return false;
	}

	@Override
	public void printErrorMessage() {
		System.out.println();

	}

}

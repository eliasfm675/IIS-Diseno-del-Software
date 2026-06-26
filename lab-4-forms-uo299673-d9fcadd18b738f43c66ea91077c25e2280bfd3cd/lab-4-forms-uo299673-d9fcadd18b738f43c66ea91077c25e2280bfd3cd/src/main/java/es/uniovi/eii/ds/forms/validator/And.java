package es.uniovi.eii.ds.forms.validator;

import java.util.List;

public class And implements Validator {
	private List<Validator> validators;
	public And(Validator...validators ) {
		this.validators = List.of(validators);
		
	}
	@Override
	public boolean validate(String value) {
		for(Validator v: validators) {
			if(!v.validate(value)) {
				v.printErrorMessage();
				return false;
			}
		}
		return true;
	}

	@Override
	public void printErrorMessage() {
		System.out.println();

	}

}

package es.uniovi.eii.ds.forms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import es.uniovi.eii.ds.forms.validator.Validator;

public class Field{

	private String label;
	private String value;
	private Validator validator;

	public Field(String label, Validator validator) {
		this.label = label;
		this.validator = validator;
	}

	
	public void prompt() {
		BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

		while(true) {
			try {
				System.out.print(label + ": ");
				value = console.readLine();
				if(validator.validate(value)) {
					break;	
				}
//				isValid = true;
//				for (char ch : value.toCharArray()) {
//					if (!Character.isDigit(ch)) {
//						isValid = false;
//						break;
//					}
//				}

			} catch (IOException e) {
				System.out.println("Error reading input. Please try again.");
			}
		} 
	}

	public String label() {
		return label;
	}


	public String value() {
		return value;
	}
}

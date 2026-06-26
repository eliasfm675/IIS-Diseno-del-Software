package es.uniovi.eii.ds.forms;

import java.io.*;

public class TextField extends Field {

	private String label;
	private String value;

	public TextField(String label) {
		super(label);
	}

	@Override
	public void prompt() {
		BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
		
		boolean isValid = false; 
		do {
			try {
				System.out.print(label + ": ");
				value = console.readLine();
				isValid = true;
				//Pense en separar este for en una clase validator(validatortextfield, validatorchoicefield y validatornumericfield que todas implementen validator)
				for (char ch : value.toCharArray()) {
					if (!Character.isLetter(ch)) {
						isValid = false;
						break;
					}
				}
				if (!isValid) {
					System.out.println("Please enter letters only.");
				}
			} catch (IOException e) {
				System.out.println("Error reading input. Please try again.");
			}
		} while (!isValid);
	}

}

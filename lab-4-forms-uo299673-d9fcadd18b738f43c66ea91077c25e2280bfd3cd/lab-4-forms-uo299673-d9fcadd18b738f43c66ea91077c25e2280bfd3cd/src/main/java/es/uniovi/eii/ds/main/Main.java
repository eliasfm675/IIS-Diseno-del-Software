package es.uniovi.eii.ds.main;

import es.uniovi.eii.ds.forms.Field;
import es.uniovi.eii.ds.forms.Form;
import es.uniovi.eii.ds.forms.validator.And;
import es.uniovi.eii.ds.forms.validator.Choice;
import es.uniovi.eii.ds.forms.validator.EqualLength;
import es.uniovi.eii.ds.forms.validator.GreaterThan;
import es.uniovi.eii.ds.forms.validator.LessThan;
import es.uniovi.eii.ds.forms.validator.Numeric;
import es.uniovi.eii.ds.forms.validator.Or;
import es.uniovi.eii.ds.forms.validator.Text;

public class Main {

	public static void main(String[] args) {
		
		Form form = new Form();

		form.add(new Field("First name", new Text()))
			.add(new Field("Surname", new Text()))
			.add(new Field("Phone",new Numeric()) )
			.add(new Field("City", new Choice("Oviedo", "Gijón", "Avilés")))
			.add(new Field("Product code", new EqualLength(4)))
			.add(new Field("Postal code", new And(new Numeric(), new EqualLength(3))))
			.add(new Field("Age", new And(new Numeric(), new GreaterThan(18))))
			.add(new Field("Salary", new And(new Or(new EqualLength(21000), new GreaterThan(21000)), new Or(new EqualLength(80000),new LessThan(80000)))))
			.add(new Field("Location", new Or(new Choice("Oviedo", "Gijon", "Avilés"), new And(new Numeric(), new EqualLength(3)) )))
			.add(new Field("Discount", new Or(new Text(), new And(new Numeric(), new EqualLength(3)))));

		form.fill();

		form.show();
	}
}

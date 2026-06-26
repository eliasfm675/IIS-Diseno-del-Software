package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Restaurant;

public class RestaurantNameEditor implements FieldEditor {

	private Restaurant restaurant;
	public RestaurantNameEditor(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	@Override
	public void setAttribute(String atribute) {
		this.restaurant.setName(atribute);

	}
	@Override
	public String getFieldName() {
		return "Name";
	}
	@Override
	public String getFieldValue() {
		return this.restaurant.name();
	}
	

}

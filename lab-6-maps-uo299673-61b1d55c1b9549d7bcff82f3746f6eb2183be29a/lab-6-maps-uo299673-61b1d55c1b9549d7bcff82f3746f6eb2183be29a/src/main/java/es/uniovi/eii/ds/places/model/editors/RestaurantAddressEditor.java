package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Restaurant;

public class RestaurantAddressEditor implements FieldEditor {

	private Restaurant restaurant;
	public RestaurantAddressEditor(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	@Override
	public void setAttribute(String atribute) {
		this.restaurant.setAddress(atribute);

	}
	@Override
	public String getFieldName() {
		return "Address";
	}
	@Override
	public String getFieldValue() {
		return this.restaurant.address();
	}
	

}

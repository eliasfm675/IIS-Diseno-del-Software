package es.uniovi.eii.ds.places.model.editors;

import es.uniovi.eii.ds.places.model.Restaurant;

public class RestaurantPhoneEditor implements FieldEditor {

	private Restaurant restaurant;
	public RestaurantPhoneEditor(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	@Override
	public void setAttribute(String atribute) {
		this.restaurant.setPhone(atribute);

	}
	@Override
	public String getFieldName() {
		return "Phone";
	}
	@Override
	public String getFieldValue() {
		return this.restaurant.phone();
	}
	

}

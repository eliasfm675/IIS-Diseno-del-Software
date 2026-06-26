package es.uniovi.eii.ds.places.model.adapters;

import es.uniovi.eii.ds.google.maps.Coordinates;
import es.uniovi.eii.ds.google.maps.Marker;
import es.uniovi.eii.ds.google.maps.Navigator;
import es.uniovi.eii.ds.places.model.Restaurant;

public class RestaurantAdapter implements Marker {
	private Restaurant restaurant;
	private Navigator navigator = new Navigator();
	public RestaurantAdapter(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	@Override
	public String getTitle() {
		return "Restaurant: " +restaurant.name();
	}

	@Override
	public Coordinates getPosition() {
		return navigator.coordinatesOf(restaurant.address());
	}

	@Override
	public String getHTMLInfo() {
		return restaurant.name() + ", " + restaurant.address() + "\n" + restaurant.phone();
	}

	@Override
	public void open() {
		restaurant.call();

	}

}

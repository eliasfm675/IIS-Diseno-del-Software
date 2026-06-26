package es.uniovi.eii.ds.places.adapter;

import es.uniovi.eii.ds.google.maps.Coordinates;
import es.uniovi.eii.ds.google.maps.Marker;
import es.uniovi.eii.ds.google.maps.Navigator;
import es.uniovi.eii.ds.places.model.Restaurant;

public class RestaurantMarkerAdapter implements Marker{
	private Restaurant restaurant;
	private Navigator nav = new Navigator();
	public RestaurantMarkerAdapter(Restaurant restaurant) {
		this.restaurant = restaurant;
	}

	@Override
	public String getTitle() {
		return "Restaurant: "+restaurant.name();
	}

	@Override
	public Coordinates getPosition() {
		return nav.coordinatesOf(restaurant.address());
	}

	@Override
	public String getHTMLInfo() {
		return restaurant.name() + "\n" + restaurant.address() + "\n" + restaurant.phone();
	}

	@Override
	public void open() {
		restaurant.call();
		
	}

}

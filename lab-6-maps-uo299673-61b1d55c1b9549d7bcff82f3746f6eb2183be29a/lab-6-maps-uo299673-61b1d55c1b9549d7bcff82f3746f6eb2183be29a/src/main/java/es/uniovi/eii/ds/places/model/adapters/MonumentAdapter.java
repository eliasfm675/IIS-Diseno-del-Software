package es.uniovi.eii.ds.places.model.adapters;

import es.uniovi.eii.ds.google.maps.Coordinates;
import es.uniovi.eii.ds.google.maps.Marker;
import es.uniovi.eii.ds.google.maps.Navigator;
import es.uniovi.eii.ds.places.model.Monument;

public class MonumentAdapter implements Marker {
	private Monument monument;
	private Navigator navigator = new Navigator();
	public MonumentAdapter(Monument monument) {
		this.monument = monument;
	}
	@Override
	public String getTitle() {
		return monument.name();
	}

	@Override
	public Coordinates getPosition() {
		return  navigator.coordinatesOf(monument.address());
	}

	@Override
	public String getHTMLInfo() {
		return monument.name() + ". Created by " + monument.author();
	}

	@Override
	public void open() {
		navigator.getDirectionsTo(monument.address());

	}

}

package es.uniovi.eii.ds.places.adapter;

import es.uniovi.eii.ds.google.maps.Coordinates;
import es.uniovi.eii.ds.google.maps.Marker;
import es.uniovi.eii.ds.google.maps.Navigator;
import es.uniovi.eii.ds.places.model.Monument;

public class MonumentMarkerAdapter implements Marker{
	private Navigator nav = new Navigator();
	private Monument monument;
	public MonumentMarkerAdapter(Monument monument) {
		this.monument = monument;
	}

	@Override
	public String getTitle() {
		return monument.name();
	}

	@Override
	public Coordinates getPosition() {
		return nav.coordinatesOf(monument.address());
	}

	@Override
	public String getHTMLInfo() {
		return monument.name() + ". " + monument.author();
	}

	@Override
	public void open() {
		nav.getDirectionsTo(monument.address());
		
	}

}

package es.uniovi.eii.ds.places.adapter;

import es.uniovi.eii.ds.google.maps.Coordinates;
import es.uniovi.eii.ds.google.maps.Marker;
import es.uniovi.eii.ds.places.model.Photo;

public class PhotoMarkerAdapter implements Marker{
	private Photo photo;
	public PhotoMarkerAdapter(Photo photo) {
		this.photo = photo;
	}

	@Override
	public String getTitle() {
		return "Photo: " + photo.description();
	}

	@Override
	public Coordinates getPosition() {
		return photo.coordinates();
	}

	@Override
	public String getHTMLInfo() {
		return photo.description() + " " + photo.user();
	}

	@Override
	public void open() {
		photo.show();
		
	}

}

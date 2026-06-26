package es.uniovi.eii.ds.places.model.adapters;

import es.uniovi.eii.ds.google.maps.Coordinates;
import es.uniovi.eii.ds.google.maps.Marker;
import es.uniovi.eii.ds.places.model.Photo;

public class PhotoAdapter implements Marker {
	private Photo photo;
	public PhotoAdapter(Photo photo) {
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
		return photo.description() + " (by " + photo.user() + ")";
	}

	@Override
	public void open() {
		photo.show();

	}

}

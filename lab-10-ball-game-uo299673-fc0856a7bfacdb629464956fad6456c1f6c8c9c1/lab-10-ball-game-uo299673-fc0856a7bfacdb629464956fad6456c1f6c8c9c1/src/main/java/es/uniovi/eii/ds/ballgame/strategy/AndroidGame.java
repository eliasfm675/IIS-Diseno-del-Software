package es.uniovi.eii.ds.ballgame.strategy;

import java.awt.Point;

import es.uniovi.eii.ds.android.AndroidAPI;
import es.uniovi.eii.ds.graphics.Image2D;

public class AndroidGame implements Platform {
	private AndroidAPI api = new AndroidAPI();
	@Override
	public Image2D loadImage(String file) {
		return api.loadResource(file);
	}

	@Override
	public Point getPosition() {
		return api.getTouch();
	}

	@Override
	public void drawBall(Image2D image, Point point) {
		 api.draw(point.x, point.y, image);

	}

}

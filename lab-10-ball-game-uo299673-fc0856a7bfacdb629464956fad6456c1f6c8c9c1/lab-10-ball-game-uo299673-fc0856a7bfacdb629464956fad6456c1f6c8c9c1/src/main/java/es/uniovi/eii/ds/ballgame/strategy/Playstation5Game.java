package es.uniovi.eii.ds.ballgame.strategy;

import java.awt.Point;

import es.uniovi.eii.ds.graphics.Image2D;
import es.uniovi.eii.ds.playstation.Playstation5API;

public class Playstation5Game implements Platform {
	private Playstation5API api = new Playstation5API();
	@Override
	public Image2D loadImage(String file) {
		return api.loadGraphics(file);
	}

	@Override
	public Point getPosition() {
		return api.getJoystick();
	}

	@Override
	public void drawBall(Image2D image, Point point) {
		api.render(point.x, point.y, image);

	}

}

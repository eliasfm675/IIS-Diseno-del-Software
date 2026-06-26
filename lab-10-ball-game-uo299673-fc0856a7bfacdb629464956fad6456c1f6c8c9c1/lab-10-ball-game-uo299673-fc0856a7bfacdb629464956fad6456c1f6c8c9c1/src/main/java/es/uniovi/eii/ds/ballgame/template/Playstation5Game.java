package es.uniovi.eii.ds.ballgame.template;

import java.awt.Point;

import es.uniovi.eii.ds.graphics.Image2D;
import es.uniovi.eii.ds.playstation.Playstation5API;

public class Playstation5Game extends BallGameTemplate {
	private Playstation5API api = new Playstation5API();
	@Override
	protected Image2D loadImage(String file) {
		return api.loadGraphics(file);
	}

	@Override
	protected Point getPosition() {
		return api.getJoystick();
	}

	@Override
	protected void drawBall(Image2D image, Point point) {
		api.render(point.x, point.y, image);

	}

}

package es.uniovi.eii.ds.ballgame.template;

import java.awt.Point;

import es.uniovi.eii.ds.android.AndroidAPI;
import es.uniovi.eii.ds.graphics.Image2D;

public class AndroidBallGame extends BallGameTemplate {
	private AndroidAPI api = new AndroidAPI();
	@Override
	protected Image2D loadImage(String file) {
		return api.loadResource(file);
	}

	@Override
	protected Point getPosition() {
		return api.getTouch();
	}

	@Override
	protected void drawBall(Image2D image, Point point) {
		 api.draw(point.x, point.y, image);

	}

}

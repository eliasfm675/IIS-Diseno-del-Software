package es.uniovi.eii.ds.ballgame.template;

import java.awt.Point;

import es.uniovi.eii.ds.graphics.Image2D;
import es.uniovi.eii.ds.windows.WindowsAPI;

public class WindowsBallGame extends BallGameTemplate {

	private WindowsAPI api = new WindowsAPI();
	@Override
	protected Image2D loadImage(String file) {
		return api.loadFile(file);
	}

	@Override
	protected Point getPosition() {
		return api.getMouseClick();
	}

	@Override
	protected void drawBall(Image2D image, Point point) {
		api.paint(point.x, point.y, image);

	}

}

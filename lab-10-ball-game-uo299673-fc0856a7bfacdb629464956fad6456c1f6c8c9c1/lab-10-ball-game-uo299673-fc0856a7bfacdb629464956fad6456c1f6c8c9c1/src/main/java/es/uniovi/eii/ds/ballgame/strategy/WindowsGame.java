package es.uniovi.eii.ds.ballgame.strategy;

import java.awt.Point;

import es.uniovi.eii.ds.graphics.Image2D;
import es.uniovi.eii.ds.windows.WindowsAPI;

public class WindowsGame implements Platform {
	private WindowsAPI api = new WindowsAPI();
	@Override
	public Image2D loadImage(String file) {
		return api.loadFile(file);
	}

	@Override
	public Point getPosition() {
		return api.getMouseClick();
	}

	@Override
	public void drawBall(Image2D image, Point point) {
		api.paint(point.x, point.y, image);

	}

}

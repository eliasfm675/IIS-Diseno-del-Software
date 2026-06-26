package es.uniovi.eii.ds.ballgame.strategy;

import java.awt.Point;

import es.uniovi.eii.ds.graphics.Image2D;

public interface Platform {
	public Image2D loadImage(String file);
	public Point getPosition();
	public void drawBall(Image2D image, Point point);
}

package es.uniovi.eii.ds.ballgame;

import java.awt.Point;

import es.uniovi.eii.ds.android.AndroidAPI;
import es.uniovi.eii.ds.ballgame.strategy.Platform;
import es.uniovi.eii.ds.graphics.Image2D;
import es.uniovi.eii.ds.playstation.Playstation5API;
import es.uniovi.eii.ds.windows.WindowsAPI;

// This class, and all the code inside this package, is supposed to be the
// complete game code, and it is what we want to reuse in the different
// platforms.


public class BallGame {
	
	// This variable decides the platform being targeted
	

	private Platform api;
	public BallGame(Platform api) {
		this.api = api;
	}

	public void play() {


		Image2D image = loadImage("ball.png");

		// This simulates the game loop
		for (int i = 0; i < 10; i++) {
			Point point = getPosition();
			// Check collision with walls
			// Update score
			// Other game logic
			// ...
			drawBall(image, point);
		}
	}



	private Image2D loadImage(String file) {
		return api.loadImage(file);
	}

	private Point getPosition() {
		return api.getPosition();
	}

	private void drawBall(Image2D image, Point point) {
		api.drawBall(image, point);
	}
}

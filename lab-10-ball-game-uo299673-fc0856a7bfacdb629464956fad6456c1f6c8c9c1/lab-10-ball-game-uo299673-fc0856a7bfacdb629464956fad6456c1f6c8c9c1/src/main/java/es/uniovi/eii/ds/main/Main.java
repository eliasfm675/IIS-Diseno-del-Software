package es.uniovi.eii.ds.main;

import es.uniovi.eii.ds.ballgame.BallGame;
import es.uniovi.eii.ds.ballgame.strategy.AndroidGame;
import es.uniovi.eii.ds.ballgame.template.AndroidBallGame;
import es.uniovi.eii.ds.ballgame.template.BallGameTemplate;

public class Main {
	
	public static void main(String[] args) {
		BallGame game = new BallGame(new AndroidGame());
		game.play();
		
		BallGameTemplate game2 = new AndroidBallGame();
		game2.play();
	}
}

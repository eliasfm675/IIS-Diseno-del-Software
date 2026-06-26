package es.uniovi.eii.ds.poll.model.visualizers;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.Visualizer;

public class PieChartVisualizer implements Visualizer{
	
	@Override
	public void check(Poll poll) {
		if(poll.yeses()+poll.noes()>3) {
			System.out.println("Drawing a pie chart...");
		}
		
	}

}

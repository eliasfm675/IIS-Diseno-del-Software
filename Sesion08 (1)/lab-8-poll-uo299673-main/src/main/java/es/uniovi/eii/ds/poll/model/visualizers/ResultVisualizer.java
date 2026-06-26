package es.uniovi.eii.ds.poll.model.visualizers;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.Visualizer;

public class ResultVisualizer implements Visualizer {

	@Override
	public void check(Poll poll) {
		System.out.println(String.format("Number of [yes] = %d // Number of [no] = %d", poll.yeses(), poll.noes()));

	}

}

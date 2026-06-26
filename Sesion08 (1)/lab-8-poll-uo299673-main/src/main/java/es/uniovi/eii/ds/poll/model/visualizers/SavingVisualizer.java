package es.uniovi.eii.ds.poll.model.visualizers;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.Visualizer;

public class SavingVisualizer implements Visualizer {

	@Override
	public void check(Poll poll) {
		System.out.println("Saving the results in a database...");

	}

}

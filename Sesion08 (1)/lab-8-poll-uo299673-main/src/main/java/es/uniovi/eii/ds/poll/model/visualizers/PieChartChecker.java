package es.uniovi.eii.ds.poll.model.visualizers;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.Visualizer;

public class PieChartChecker implements Visualizer {
	private Visualizer pcv = new PieChartVisualizer();
	public int interval;
	public PieChartChecker(Visualizer pcv, int interval) {
		this.pcv = pcv;
		this.interval = interval;
	}
	@Override
	public void check(Poll poll) {
		interval++;
		if(poll.yeses()+poll.noes()>3) {
			pcv.check(poll);
		}

	}

}

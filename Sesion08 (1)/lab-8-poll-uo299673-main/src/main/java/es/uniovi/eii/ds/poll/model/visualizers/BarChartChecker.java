package es.uniovi.eii.ds.poll.model.visualizers;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.Visualizer;

public class BarChartChecker implements Visualizer {
	private Visualizer bcv = new BarChartVisualizer();
	private int interval;
	public BarChartChecker(Visualizer bcv, int interval) {
		this.bcv = bcv;
		this.interval = interval;
	}

	@Override
	public void check(Poll poll) {
		interval++;
		if(interval %3==0) {
			bcv.check(poll);
		}
	}

}

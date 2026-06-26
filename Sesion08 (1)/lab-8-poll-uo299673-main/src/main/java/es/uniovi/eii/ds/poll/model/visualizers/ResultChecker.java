package es.uniovi.eii.ds.poll.model.visualizers;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.Visualizer;

public class ResultChecker implements Visualizer {
	private Visualizer rv = new ResultVisualizer();
	private int interval;
	public ResultChecker(Visualizer rv, int interval) {
		this.rv = rv;
		this.interval = interval;
	}
	@Override
	public void check(Poll poll) {
		interval++;
		if(interval>4 && interval %2 ==0) {
			rv.check(poll);
		}
	}

}

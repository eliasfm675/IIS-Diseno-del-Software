package es.uniovi.eii.ds.poll.model.observers;

import es.uniovi.eii.ds.poll.model.Poll;

public class StateObserver implements Observer {

	@Override
	public void check(Poll poll) {
		if(poll.yeses() + poll.noes() >=4 && (poll.yeses() + poll.noes()) % 2 ==0 ) {
			updateBarChart();
		}

	}
	private void updateBarChart() {
		System.out.println("Drawing a bar chart...");
	}

}

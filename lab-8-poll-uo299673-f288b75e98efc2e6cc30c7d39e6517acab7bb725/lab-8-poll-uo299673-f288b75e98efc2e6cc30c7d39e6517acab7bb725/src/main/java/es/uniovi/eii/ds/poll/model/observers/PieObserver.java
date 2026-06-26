package es.uniovi.eii.ds.poll.model.observers;

import es.uniovi.eii.ds.poll.model.Poll;

public class PieObserver implements Observer{


	@Override
	public void check(Poll poll) {
		if(poll.yeses() + poll.noes() >=3) {
			updatePieChart();
		}
		
	}
	private void updatePieChart() {
		System.out.println("Drawing a pie chart...");
	}


}

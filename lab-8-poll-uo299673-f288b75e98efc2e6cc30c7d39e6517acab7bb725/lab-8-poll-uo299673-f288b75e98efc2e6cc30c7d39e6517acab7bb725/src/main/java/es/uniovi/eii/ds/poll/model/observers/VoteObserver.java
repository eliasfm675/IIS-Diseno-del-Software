package es.uniovi.eii.ds.poll.model.observers;

import es.uniovi.eii.ds.poll.model.Poll;

public class VoteObserver implements Observer {
	private int votes = 0;
	@Override
	public void check(Poll poll) {
		if(votes!=poll.yeses()+poll.noes()) {
			saveResults();
			votes=poll.yeses()+poll.noes();
		}

	}
	private void saveResults() {
		System.out.println("Saving the results in a database...");
	}

}

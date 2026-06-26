package es.uniovi.eii.ds.poll.model.observers;

import es.uniovi.eii.ds.poll.model.Poll;

public interface Observer {
	public void check(Poll poll);
}

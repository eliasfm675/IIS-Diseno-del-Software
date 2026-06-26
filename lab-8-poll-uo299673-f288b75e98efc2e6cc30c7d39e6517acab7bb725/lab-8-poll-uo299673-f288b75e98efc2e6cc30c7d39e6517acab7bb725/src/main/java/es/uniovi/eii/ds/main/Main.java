package es.uniovi.eii.ds.main;

import java.io.*;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.observers.PieObserver;
import es.uniovi.eii.ds.poll.model.observers.StateObserver;
import es.uniovi.eii.ds.poll.model.observers.VoteObserver;
import es.uniovi.eii.ds.poll.ui.PollConsoleUI;

public class Main {
	
	public static void main(String[] args) throws IOException {
		Poll poll = new Poll("Are you in favor of nuclear energy?");
		poll.addObserver(new PieObserver());
		poll.addObserver(new StateObserver());
		poll.addObserver(new VoteObserver());

		PollConsoleUI ui = new PollConsoleUI();
		ui.fill(poll);
	}
}
package es.uniovi.eii.ds.main;

import java.io.IOException;

import es.uniovi.eii.ds.poll.model.Poll;
import es.uniovi.eii.ds.poll.model.visualizers.BarChartChecker;
import es.uniovi.eii.ds.poll.model.visualizers.BarChartVisualizer;
import es.uniovi.eii.ds.poll.model.visualizers.PieChartChecker;
import es.uniovi.eii.ds.poll.model.visualizers.PieChartVisualizer;
import es.uniovi.eii.ds.poll.model.visualizers.ResultChecker;
import es.uniovi.eii.ds.poll.model.visualizers.ResultVisualizer;
import es.uniovi.eii.ds.poll.model.visualizers.SavingVisualizer;
import es.uniovi.eii.ds.poll.ui.PollConsoleUI;

public class Main {
	
	public static void main(String[] args) throws IOException {
		Poll poll = new Poll("Are you in favor of nuclear energy?");
		int interval = 0;
		poll.addVisualizer(new BarChartChecker(new BarChartVisualizer(), interval));
		poll.addVisualizer(new PieChartChecker(new PieChartVisualizer(), interval));
		poll.addVisualizer(new SavingVisualizer());
		poll.addVisualizer(new ResultChecker(new ResultVisualizer(), interval));
		PollConsoleUI ui = new PollConsoleUI();
		ui.fill(poll);
	}
}
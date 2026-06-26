package es.uniovi.eii.ds.poll.model;

import java.util.ArrayList;
import java.util.List;

public class Poll 
{
	private int yeses;
	private int noes;
	private String question;
	private List<Visualizer> visualizers = new ArrayList<>();
	
	public Poll(String question) {
		this.question = question;
	}

	public String question() {
		return question;
	}

	public int yeses() {
		return yeses;
	}

	public int noes() {
		return noes;
	}

	public void recordYes() {
		yeses++;
		updateVisualizers();
	}

	public void recordNo() {
		noes++;
		updateVisualizers();
	}
	public void addVisualizer(Visualizer v) {
		visualizers.add(v);
	}
	public void removeVisualizer(Visualizer v) {
		visualizers.remove(v);
	}
	private void updateVisualizers() {
		for(Visualizer v: visualizers) {
			v.check(this);
		}
	}

}

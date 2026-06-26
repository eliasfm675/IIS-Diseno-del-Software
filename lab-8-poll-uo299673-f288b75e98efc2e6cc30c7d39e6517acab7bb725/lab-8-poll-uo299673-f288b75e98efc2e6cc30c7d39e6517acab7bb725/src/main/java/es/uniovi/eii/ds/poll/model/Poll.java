package es.uniovi.eii.ds.poll.model;

import java.util.ArrayList;
import java.util.List;

import es.uniovi.eii.ds.poll.model.observers.Observer;


public class Poll 
{
	private int yeses;
	private int noes;
	private String question;
	private List<Observer> observers = new ArrayList<Observer>();
	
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
		notifyObservers();
	}

	public void recordNo() {
		noes++;
		notifyObservers();
	}
	private void notifyObservers() {
		for(Observer o: observers) {
			o.check(this);
		}
	}
	public void addObserver(Observer obs) {
		observers.add(obs);
	}
	public void removeObserver(Observer obs) {
		observers.remove(obs);
	}




	
}

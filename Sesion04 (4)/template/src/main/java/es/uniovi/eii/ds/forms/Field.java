package es.uniovi.eii.ds.forms;

public abstract  class  Field {
	private String label;
	private String value;
	public Field(String label) {
		this.label = label;
	}
	
	public abstract void prompt();
	public String label() {
		return label;
	}
	public String value(){
		return value;
	}
}

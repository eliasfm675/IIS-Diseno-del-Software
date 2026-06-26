package es.uniovi.eii.ds.main;

public class MyStack {
	private static final int SIZE = 32;
	private  int sp;
	private  int[] content;
	public MyStack() {
		this.sp = 0;
		this.content = new int[SIZE];
	}
	public void push(int value) {
		content[sp] = value;
		sp++;
	}

	 public int pop() {
		sp--;
		return content[sp];
	}
}

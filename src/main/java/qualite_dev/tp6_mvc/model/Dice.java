package main.java.qualite_dev.tp6_mvc.model;

public class Dice implements IDice{
	private int maxSize;
	private int value;

	public Dice(int maxSize) {
		this.maxSize = maxSize;
		this.value = 1;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}

	public int getMaxSize(){
		return maxSize;
	}
	
	public int throwDice() {
		return (int) (Math.random() * maxSize + 1);
	}

	public String getMaxSize() {
		return null;
	}
	
}

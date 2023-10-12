package main.java.qualite_dev.tp6_mvc.model;

public class Dice implements IDice{
	int maxSize;
	int value;

	public Dice(int value) {
		this.value = value;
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
	
}

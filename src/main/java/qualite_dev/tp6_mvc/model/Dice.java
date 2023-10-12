package main.java.qualite_dev.tp6_mvc.model;

public class Dice {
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
	
	public int throwDice(int size) {
		return 0;
	}

	public String getMaxSize() {
		return null;
	}
	
}

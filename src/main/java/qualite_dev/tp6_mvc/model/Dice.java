package main.java.qualite_dev.tp6_mvc.model;

import main.utils.Subject;

public class Dice extends Subject implements IDice{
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
		notifyObservers(value);
	}

	public int getMaxSize(){
		return maxSize;
	}
	
	public int throwDice() {
		int i = (int) (Math.random() * maxSize + 1);
		this.setValue(i);
		return i;
	}
	
	public int throwDiceWithMultiplier(int m) {
		int i = (int) (Math.random() * maxSize + 1);
		this.setValue(i*m);
		return i*m;
	}
	
	public int throwDiceWithAdditionner(int a) {
		int i = (int) (Math.random() * maxSize + 1);
		this.setValue(i+a);
		return i+a;
	}
	
}

package main.java.qualite_dev.tp6_mvc.controller;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class DiceController {
	Button button;
	Label face;
	int size;
	public DiceController(int size) {
		super();
		this.size = size;
		this.face=new Label();
		this.button=new Button("lancer dé "+this.size);
	}
	
}

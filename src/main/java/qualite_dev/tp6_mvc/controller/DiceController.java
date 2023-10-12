package main.java.qualite_dev.tp6_mvc.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import main.java.qualite_dev.tp6_mvc.model.Dice;

public class DiceController {
	Button button;
	Label face;
	Dice dice;
	public DiceController(int size, Dice dice) {
		super();
		this.dice=dice;
		this.face=new Label();
		this.button=new Button("lancer dé "+this.dice.getMaxSize());
		button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
            }
        });
	}
	
}

package main.java.qualite_dev.tp6_mvc.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import main.java.qualite_dev.tp6_mvc.model.Dice;

public class DiceController implements IDiceController{
	private Button button;
	private Label label;
	private Dice dice;
	public DiceController(Dice dice) {
		super();
		this.dice=dice;
		this.label=new Label();
		this.button=new Button("lancer dé "+this.dice.getMaxSize());
		button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
            }
        });
	}
	public Button getButton() {
		return button;
	}
	public void setButton(Button button) {
		this.button = button;
	}
	public Label getLabel() {
		return label;
	}
	public void setLabel(Label label) {
		this.label = label;
	}
	public Dice getDice() {
		return dice;
	}
	public void setDice(Dice dice) {
		this.dice = dice;
	}
	@Override
	public int throwDice() {
		return this.dice.throwDice();
	}
	
	
}

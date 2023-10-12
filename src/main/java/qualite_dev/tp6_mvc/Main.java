package main.java.qualite_dev.tp6_mvc;

import main.java.qualite_dev.tp6_mvc.model.Dice;
import main.java.qualite_dev.tp6_mvc.view.TextView;

import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

public class Main extends Application{
	public static void main(String[] args) {
		launch(args);
	}
	
	public void start(Stage stage) throws Exception{
		Dice d6 = new Dice(6);
		TextView tv = new TextView(d6);
		tv.show();
	}
}

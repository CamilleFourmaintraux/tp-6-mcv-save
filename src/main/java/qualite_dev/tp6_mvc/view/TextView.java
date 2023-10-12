package main.java.qualite_dev.tp6_mvc.view;

//--module-path /home/public/javafx-sdk-17.0.2/lib --add-modules=javafx.controls

import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
//import fr.univlille.iutinfo.r304.utils.Subject;
import main.java.qualite_dev.tp6_mvc.controller.DiceController;
import main.java.qualite_dev.tp6_mvc.model.Dice;
import main.utils.Observer;
import main.utils.Subject;

public class TextView extends Stage implements IDiceView, Observer{
	Dice dice;
	DiceController dc;

	public TextView(Dice dice) {
		super();
		this.dice = dice;
		this.dc = new DiceController(dice);
		this.generateView();
	}
	
	public void generateView() {
		VBox vbox = new VBox();
		HBox hboxButtons = new HBox();
		HBox hboxLabels = new HBox();
		vbox.getChildren().add(hboxButtons);
		vbox.getChildren().add(hboxLabels);
		hboxButtons.getChildren().add(dc.getButton());
		hboxLabels.getChildren().add(dc.getLabel());
		Scene scene = new Scene(vbox,300,200);
		this.setScene(scene);
	}

	@Override
	public int getDisplayedValue() {
		return Integer.parseInt(this.dc.getLabel().getText());
	}

	@Override
	public void update(Subject subj) {
		this.dc.getLabel().setText(""+dice.getValue());
		
	}

	@Override
	public void update(Subject subj, Object data) {
		this.dc.getLabel().setText(""+dice.getValue());
		
	}
	
	/*@Override
	public void update(Subject subj) {
		if(this.principal.getClass()==TextField.class) {
			((TextField) this.principal).setText(""+model.getTemperature());
		}else if(this.principal.getClass()==Slider.class) {
			((Slider)this.principal).setValue(model.getTemperature());
		}
		
	}

	@Override
	public void update(Subject subj, Object data) {
		if(this.principal.getClass()==TextField.class) {
			((TextField) this.principal).setText(""+model.getTemperature());
		}else if(this.principal.getClass()==Slider.class) {
			((Slider)this.principal).setValue(model.getTemperature());
		}
	}*/
	
}

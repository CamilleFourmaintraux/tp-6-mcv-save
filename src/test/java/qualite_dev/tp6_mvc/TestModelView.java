package test.java.qualite_dev.tp6_mvc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.application.Platform;
import main.java.qualite_dev.tp6_mvc.model.Dice;
import main.java.qualite_dev.tp6_mvc.model.IDice;
import main.java.qualite_dev.tp6_mvc.view.ITextView;
import main.java.qualite_dev.tp6_mvc.view.TextView;

public class TestModelView {

    private IDice model;
    private ITextView view;

    @BeforeEach
	public void setUp() {
        model = new Dice(6);
	}


    @Test
	public void test_value_change_everywhere() {
		model.setValue(5);
        //view = new TextView((Dice) model);
	}

}

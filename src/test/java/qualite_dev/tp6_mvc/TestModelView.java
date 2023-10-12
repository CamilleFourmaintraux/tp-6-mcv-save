package test.java.qualite_dev.tp6_mvc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.application.Platform;
import main.java.qualite_dev.tp6_mvc.model.Dice;
import main.java.qualite_dev.tp6_mvc.model.IDice;
import main.java.qualite_dev.tp6_mvc.view.IDiceView;
import main.java.qualite_dev.tp6_mvc.view.TextView;

public class TestModelView {
    public static final double DELTA = 0.005;

    private IDice model;
    private IDiceView view;

    @BeforeEach
	public void setUp() {
        model = new Dice(6);
        view = new TextView((Dice) model);
	}


    @Test
	public void test_value_change_everywhere() {
		model.setValue(5);
        assertEquals(5, view.getDisplayedValue(), DELTA);
	}

}

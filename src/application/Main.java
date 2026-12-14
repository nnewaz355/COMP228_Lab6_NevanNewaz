package application;
	
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class Main extends Application {
	
	//TODO: Instantiate the classes
	// - Elements
	private final Label minLabel = new Label("Minimum number:");
	private final Label maxLabel = new Label("Maximum number:");
	private final Label qtyLabel = new Label("Quantity of balls:");
	private final Slider minField = new Slider(1,100,1);
	private final Slider maxField = new Slider(1,100,49);;
	private final Slider qtyField = new Slider(1,6,6);
	private final GridPane form = new GridPane();
	private final Button generate = new Button("Generate Lotto Numbers");
	private final Label lottoNumbersLabel = new Label();
	private final Label lottoNumbers = new Label();
	
	
	// - Containers
		private final VBox lottoResults = new VBox(8, lottoNumbersLabel, lottoNumbers); 
		private final VBox quickPickLotto = new VBox(8, form, generate, lottoResults); 
	
		private final Hashtable<Integer, String> runResults = new Hashtable<>();
		
	@Override
	public void start(Stage primaryStage) {
		//Styles
		lottoNumbers.setStyle("-fx-font-weight: bold");
		
		//Slider settings
		minField.setMajorTickUnit(1);
		maxField.setMajorTickUnit(1);
		qtyField.setMajorTickUnit(1);
		minField.setMinorTickCount(0);
		maxField.setMinorTickCount(0);
		qtyField.setMinorTickCount(0);
		minField.setBlockIncrement(1);
		maxField.setBlockIncrement(1);
		qtyField.setBlockIncrement(1);
		minField.setSnapToTicks(true);
		maxField.setSnapToTicks(true);
		qtyField.setSnapToTicks(true);
		minField.setShowTickLabels(true);
		maxField.setShowTickLabels(true);
		qtyField.setShowTickLabels(true);
		minField.setShowTickMarks(true);
		maxField.setShowTickMarks(true);
		qtyField.setShowTickMarks(true);
		
		//Align items to middle.
		quickPickLotto.setAlignment(Pos.CENTER);
		lottoResults.setAlignment(Pos.CENTER);
		
		//Populate Form
		form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));
        form.add(minLabel, 0, 0);
        form.add(minField, 1, 0);
        form.add(maxLabel, 0, 1);
        form.add(maxField, 1, 1);
        form.add(qtyLabel, 0, 2);
        form.add(qtyField, 1, 2);
        
        generate.setOnAction(e -> {
        	List<Integer> numbers = generateLottoNumbers((int) qtyField.getValue(),(int) minField.getValue(),(int) maxField.getValue());
        	lottoNumbersLabel.setText("Your lotto numbers are:");
        	
        	int i = numbers.size();
        	String nums = "";
        	for (int n: numbers) {
        		nums += n;
        		i -= 1;
        		
        		if (i>0) {
        			nums += ", ";
        		}
        	}
        	
        	lottoNumbers.setText(nums);
        	
        });
        
		BorderPane root = new BorderPane();
		
		root.setCenter(quickPickLotto);
		
		primaryStage.setTitle("Quick Pick Lotto"); // Set the stage title
		primaryStage.setScene(new Scene(root)); // Place the scene in the stage
		primaryStage.show(); // Display the stage
	}
	
	public static List<Integer> generateLottoNumbers(int count, int min, int max) {
        if (count <= 0 || min > max || (max - min + 1) < count) {
            throw new IllegalArgumentException("Invalid parameters for lotto number generation.");
        }

        SecureRandom secureRandom = new SecureRandom();
        //create an object of secureRandom class
        List<Integer> availableNumbers = new ArrayList<>();
        for (int i = min; i <= max; i++) {
            availableNumbers.add(i);
        }

        Collections.shuffle(availableNumbers, secureRandom); // Shuffle using SecureRandom

        List<Integer> selectedNumbers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            selectedNumbers.add(availableNumbers.get(i));
        }
        Collections.sort(selectedNumbers); // Optional: sort the numbers for display
        return selectedNumbers;
    }
	
	private void runTask(Task<?> task) {
		Thread t = new Thread(task, "ATM-Background-Worker");
		t.setDaemon(true);
		t.start();
	}
	
	private String error(Throwable t) {
		return t==null||t.getMessage()==null?"Unexpected error":t.getMessage();
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}

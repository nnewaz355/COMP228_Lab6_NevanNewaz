package application;
	
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class Main extends Application {
	
	//TODO: Instantiate the classes
	// - Elements
	public final Label minLabel = new Label("Minimum number:");
	public final Label maxLabel = new Label("Maximum number:");
	public final Label qtyLabel = new Label("Quantity of balls:");
	public final Label runsLabel = new Label("Quantity of runs:");
	public final TextField minField = new TextField();
	public final TextField maxField = new TextField();
	public final TextField qtyField = new TextField();
	public final TextField runsField = new TextField();
	public final GridPane form = new GridPane();
	public final Button generate = new Button("Generate Lotto Numbers");
	public final Label lottoNumbersLabel = new Label();
	public final TextArea lottoNumbers = new TextArea();
	Hashtable<String, String> resultsTable = new Hashtable<>();  
	
	GenerateHandler genHandler = new GenerateHandler(this);
	// - Containers
		private final VBox lottoResults = new VBox(8, lottoNumbersLabel, lottoNumbers); 
		private final VBox quickPickLotto = new VBox(8, form, generate, lottoResults); 
	
		private final Hashtable<Integer, String> runResults = new Hashtable<>();
		
	@Override
	public void start(Stage primaryStage) {
		//Styles
		lottoNumbers.setStyle("-fx-font-weight: bold");
		
		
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
        form.add(runsLabel, 0, 3);
        form.add(runsField, 1, 3);
        
        //load results into hashtable
        loadResultsIntoHashTable();
        
        
        // call the method... 
        
       
        
        generate.setOnAction(genHandler);
        
        /*lottoNumbersLabel.setText("Your lotto numbers are:");
    	List<Integer> numbers = generateLottoNumbers(Integer.parseInt(qtyField.getValue()),Integer.parseInt(minField.getValue()),Integer.parseInt(maxField.getValue()));
    	
    	int i = numbers.size();
    	String nums = "";
    	for (int n: numbers) {
    		nums += n;
    		i -= 1;
    		
    		if (i>0) {
    			nums += ", ";
    		}
    	}
    	
    	lottoNumbers.setText(nums);*/
        
		BorderPane root = new BorderPane();
		
		root.setCenter(quickPickLotto);
		
		primaryStage.setTitle("Quick Pick Lotto"); // Set the stage title
		primaryStage.setScene(new Scene(root)); // Place the scene in the stage
		primaryStage.show(); // Display the stage
	}
	
	
	public void loadResultsIntoHashTable() {
		try (Connection conn = Database.getDBConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery("SELECT run_number, numbers FROM lotto_results")) {

	            // Process the result set and populate the HashMap
	            while (rs.next()) {
	                String runNumber = rs.getString("run_number");
	                String numbers = rs.getString("numbers");
	                resultsTable.put(runNumber, numbers); // Store data in the map or table.. 
	            }
	            System.out.println("Data loaded into HashTable");

	        } catch (SQLException e) {
	            e.printStackTrace();
	            return;
	        } catch (NullPointerException e) {
	        	//Even though I solved the defect, I will keep this catch for defensive purposes
	        	lottoNumbersLabel.setText("Could not load into Hash Table!");
	        }
	    }
	
	public static void main(String[] args) {
		launch(args);
	}
}

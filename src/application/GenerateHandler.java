package application;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

// import the class.. 

public class GenerateHandler implements EventHandler<ActionEvent> {
	private final Main main;
	private final LottoResultsDao dao = new LottoResultsDao();

    public GenerateHandler(Main main) {
        this.main = main;
    }
	
	@Override
	public void handle(ActionEvent e) {  
		try {
			List<Thread> threads = new ArrayList<>();
			List<LottoThread> tasks = new ArrayList<>();
			int min = Integer.parseInt(main.minField.getText().trim());
	        int max = Integer.parseInt(main.maxField.getText().trim());
	        int qty = Integer.parseInt(main.qtyField.getText().trim());
	        int runs = Integer.parseInt(main.runsField.getText().trim());
	        
	        if (runs <1 || runs > 5) {
	        	main.lottoNumbersLabel.setText("Can only generate between 1 and 5 runs.");
	        	main.generate.setDisable(false);
	        	main.lottoNumbers.setText(""); //intercept a MISS where lottoNumbers stay displayed even after illegal arguments
	        	return;
	        }
	        
	        if (min < 0 || min > 100 || max < 0 || max > 100) {
	        	main.lottoNumbersLabel.setText("Number limits must be between 0 and 100");
	        	main.generate.setDisable(false);
	        	main.lottoNumbers.setText(""); //intercept a MISS where lottoNumbers stay displayed even after illegal arguments
	        	return;
	        }
			
			
			main.lottoNumbersLabel.setText("Generating numbers and saving...");
			main.generate.setDisable(true);
			for (int i = 0; i < runs; i++) {
				int runNumber = i+1;
				
				LottoThread task = new LottoThread(runNumber, qty, min, max, main);
				Thread thread = new Thread(task);

				tasks.add(task);
                threads.add(thread);
                thread.start();
			}
			String lottoNosText = "";
			for (int i = 0; i<threads.size(); i++) {
				threads.get(i).join();
				LottoThread task = tasks.get(i);
				if (task.getError() != null) {
				    main.lottoNumbersLabel.setText("Error on Run " + (i + 1) + ":");
				    main.lottoNumbers.setText(task.getError().getMessage());
				    main.generate.setDisable(false);
				    return;
				}
				String line = "Run " + (i+1) + ": " + task.getFormatted()+"\n";
				lottoNosText += line;
			}
			main.lottoNumbers.setText(lottoNosText);
        	main.lottoNumbersLabel.setText("Your lotto numbers are: ");
        	//reused pattern from Week 10 Lab
			for (int i = 1; i<=main.resultsTable.size(); i++) {
				//reused pattern from Week 10 Lab
				int resultId = dao.saveResults(i, main.resultsTable.get(i));
				if (resultId > 0) {
					System.out.println("Run "+ i + " successfully inserted into database!");
				} else {
					throw new SQLException("Failed to insert Run " + i + " into database.");
				}
			}
        	main.generate.setDisable(false);
		} catch (NumberFormatException ex) {
            main.lottoNumbersLabel.setText("Input Error:");
            main.lottoNumbers.setText("Please complete all fields and enter valid integers.");
            main.generate.setDisable(false);
        } catch (Exception ex) { //Potential blunder intercepted
            main.lottoNumbersLabel.setText("Unexpected Error!");
            main.lottoNumbers.setText(ex.getMessage() != null ? ex.getMessage() : "An unexpected error occurred.");
            main.generate.setDisable(false);
        }
		
		
	}
}

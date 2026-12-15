package application;

import java.util.List;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

// import the class.. 

public class GenerateHandler implements EventHandler<ActionEvent> {
	private final Main main;

    public GenerateHandler(Main main) {
        this.main = main;
    }
	
	@Override
	public void handle(ActionEvent e) {  
		try {
			int min = Integer.parseInt(main.minField.getText().trim());
	        int max = Integer.parseInt(main.maxField.getText().trim());
	        int qty = Integer.parseInt(main.qtyField.getText().trim());
	        int runs = Integer.parseInt(main.runsField.getText().trim());
	        
			List numbers = RandomNos.generateLottoNumbers(qty, min, max);
			
			main.lottoNumbersLabel.setText("Generating numbers and saving...");
			main.generate.setDisable(true);
			for (int i = 0; i < runs; i++) {
				int runNumber = i+1;
				
				Thread thread =
                        new Thread(
                                new LottoThread(runNumber, qty, min, max, main));

                thread.start();
			}
			
		} catch (NumberFormatException ex) {
            main.lottoNumbersLabel.setText("Input Error:");
            main.lottoNumbers.setText("Please enter valid integers.");
            main.generate.setDisable(false);
        } catch (Exception ex){
        	main.lottoNumbersLabel.setText("Unexpected Error!");
        }finally {
        	main.loadResultsIntoHashTable();
        	main.lottoNumbersLabel.setText("Your lotto numbers are: ");
        	main.generate.setDisable(false);
        }
		
		
		
	}
}

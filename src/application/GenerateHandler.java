package application;

import java.util.ArrayList;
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
			main.generate.setDisable(true);
			List<Thread> threads = new ArrayList<>();
			List<LottoThread> tasks = new ArrayList<>();
			int min = Integer.parseInt(main.minField.getText().trim());
	        int max = Integer.parseInt(main.maxField.getText().trim());
	        int qty = Integer.parseInt(main.qtyField.getText().trim());
	        int runs = Integer.parseInt(main.runsField.getText().trim());
	        
	        if (runs <1 || runs > 5) {
	        	main.lottoNumbersLabel.setText("Can only generate between 1 and 5 runs.");
	        	main.generate.setDisable(false);
	        	return;
	        }
	        
			List numbers = RandomNos.generateLottoNumbers(qty, min, max);
			
			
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
				String line = "Run " + (i+1) + ": " + task.getFormatted()+"\n";
				lottoNosText += line;
			}
			main.lottoNumbers.setText(lottoNosText);
        	main.lottoNumbersLabel.setText("Your lotto numbers are: ");
        	main.generate.setDisable(false);
		} catch (NumberFormatException ex) {
            main.lottoNumbersLabel.setText("Input Error:");
            main.lottoNumbers.setText("Please complete all fields and enter valid integers.");
            main.generate.setDisable(false);
        } catch (Exception ex){
        	main.lottoNumbersLabel.setText("Unexpected Error!");
        }
		
		
	}
}

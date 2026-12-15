package application;

import java.sql.SQLException;
import java.util.List;

import javafx.application.Platform;

public class LottoThread implements Runnable {

	private final int runNumber;
	private final int qty;
	private final int min;
	private final int max;
	private final Main main;
	private final LottoResultsDao dao = new LottoResultsDao();
	private String formatted;

	public LottoThread(int runNumber, int qty, int min, int max, Main main) {
		this.runNumber = runNumber;
		this.qty = qty;
		this.min = min;
		this.max = max;
		this.main = main;
	}

	@Override
	public void run() {
		try {
			List<Integer> numbers = RandomNos.generateLottoNumbers(qty, min, max);

			formatted = numbers.toString().replace("[", "").replace("]", "");

			dao.saveResults(runNumber, formatted);

			synchronized (main.resultsTable) {
				main.resultsTable.put("Run " + runNumber, formatted);
			}
			
		} catch (Exception ex) {
			Platform.runLater(() -> {
				main.lottoNumbersLabel.setText("Error on Run " + runNumber + ":");
				main.lottoNumbers.setText("Unexpected error!");
			});
		}
	}
	
	public String getFormatted() {
		return formatted;
	}
}

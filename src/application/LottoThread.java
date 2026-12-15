package application;

import java.util.List;

public class LottoThread implements Runnable {

	private final int runNumber;
	private final int qty;
	private final int min;
	private final int max;
	private final Main main;
	private String formatted;
	private Exception error;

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

			synchronized (main.resultsTable) {
				main.resultsTable.put("Run " + runNumber, formatted);
			}
			
		} catch (Exception ex) {
			error = ex;
		}
	}
	
	public String getFormatted() {
		return formatted;
	}

	public Exception getError() {
		// TODO Auto-generated method stub
		return error;
	}
}

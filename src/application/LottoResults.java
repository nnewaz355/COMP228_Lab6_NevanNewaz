package application;

public class LottoResults {
	private final int runNumber;
	private final String numbers;
	
	public LottoResults(int runNumber, String numbers) {
		this.runNumber = runNumber;
		this.numbers = numbers;
	}

	public int getRunNumber() {
		return runNumber;
	}

	public String getNumbers() {
		return numbers;
	}
}

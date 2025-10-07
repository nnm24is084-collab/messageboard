package producerconsumer;

public class Producer extends Thread {
	private MessageBoard board;
	public Producer(MessageBoard b) {
		this.board=b;
	}
	@Override
	public void run() {
		String[]msgs= {
				"exam on monday",
				"holiday on tuesday",
		        "workshop on wednesday"
		};
		for(String msg:msgs) {
			board.put(msg);
			try {
				Thread.sleep(1000);
			}catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}}
		
	



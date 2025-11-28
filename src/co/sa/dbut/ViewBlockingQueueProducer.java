package co.sa.dbut;

import java.util.List;
import java.util.concurrent.BlockingQueue;

import co.sa.mods.RegAddView;

public class ViewBlockingQueueProducer implements Runnable {
	protected BlockingQueue<RegAddView> bQueue;
	
	public ViewBlockingQueueProducer(BlockingQueue<RegAddView> b) {
		this.bQueue=b;
	}
	
	@Override
	public void run() {
		List<RegAddView> li=(new DbUtilsCls()).retRegAd();
		li.stream().forEach(n->{
			try {
				Thread.sleep(1000);
				bQueue.add(n);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		});
	}
}

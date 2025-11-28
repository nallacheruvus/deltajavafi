package co.sa.dbut;

import java.util.concurrent.BlockingQueue;

import co.sa.mods.RegAddView;

public class ViewBlockingQueueConsumer implements Runnable {
	protected BlockingQueue<RegAddView> bQueue;

	public ViewBlockingQueueConsumer(BlockingQueue<RegAddView> b) {
		this.bQueue = b;
	}

	@Override
	public void run() {
		int i=0;
		while(i<5) {
			try {
				System.out.println(bQueue.take());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			i++;
		}
	}

}

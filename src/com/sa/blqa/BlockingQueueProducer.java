package com.sa.blqa;

import java.util.concurrent.BlockingQueue;

public class BlockingQueueProducer implements Runnable {

	protected BlockingQueue<String> bQueue;
	public BlockingQueueProducer(BlockingQueue<String> b) {
		this.bQueue=b;
	}
	
	@Override
	public void run() {
		try {
			Thread.sleep(5000);
			bQueue.put("First String");
			Thread.sleep(4000);
			bQueue.put("Second String");
			Thread.sleep(3000);
			bQueue.put("Third String");
			Thread.sleep(2000);
			bQueue.put("Fourth String");
			Thread.sleep(1000);
			bQueue.put("Fifth String");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

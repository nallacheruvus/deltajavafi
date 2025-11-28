package com.sa.blqa;

import java.util.concurrent.BlockingQueue;

public class BlockingQueueConsumer implements Runnable {
	protected BlockingQueue<String> bQueue;
	public BlockingQueueConsumer(BlockingQueue<String> b) {
		this.bQueue=b;
	}
	@Override
	public void run() {
			try {
				System.out.println(bQueue.take());
				System.out.println(bQueue.take());
				System.out.println(bQueue.take());
				System.out.println(bQueue.take());
				System.out.println(bQueue.take());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
	}

}

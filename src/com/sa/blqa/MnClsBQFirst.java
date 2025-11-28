package com.sa.blqa;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class MnClsBQFirst {
	public static void main(String[] args) {
		BlockingQueue<String> bq=new ArrayBlockingQueue<String>(5);
		BlockingQueueProducer prod=new BlockingQueueProducer(bq);
		BlockingQueueConsumer cons=new BlockingQueueConsumer(bq);
		new Thread(prod).start();
		new Thread(cons).start();
		//grpc
	}
}

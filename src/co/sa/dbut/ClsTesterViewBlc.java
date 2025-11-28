package co.sa.dbut;

import java.util.Arrays;

public class ClsTesterViewBlc implements DbConsts {
	public static void main(String[] args) {
		ViewBlockingQueueProducer prod=new ViewBlockingQueueProducer(myQueue);
		ViewBlockingQueueConsumer cons=new ViewBlockingQueueConsumer(myQueue);
		Thread thrProd=new Thread(prod);
		Thread thrCons=new Thread(cons);
		var arr=new Thread[] {thrProd,thrCons};
		Arrays.asList(arr).stream().forEach(n->{
			n.start();
		});
	}
}

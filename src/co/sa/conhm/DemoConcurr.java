package co.sa.conhm;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import co.sa.dbut.DbUtilsCls;
import co.sa.mods.RegAddView;

public class DemoConcurr extends Thread {
	static CopyOnWriteArrayList<String> myList = new CopyOnWriteArrayList<String>();

	@Override
	public void run() {
		myList.add("Joseph John Howard");
	}

	public static void main(String[] args) throws InterruptedException {
		List<RegAddView> li = (new DbUtilsCls()).retRegAd();
		List<String> lia = li.stream().map(n -> "Name:" + n.name() + "\nAddress:" + n.address())
				.collect(Collectors.toList());
		lia.stream().forEach(n -> {
			myList.add(n);
		});
		DemoConcurr demo = new DemoConcurr();
		demo.start();
		Thread.sleep(5000);
		Iterator<String> itra = myList.listIterator();
		itra.forEachRemaining(new Consumer<String>() {
			@Override
			public void accept(String t) {
				System.out.println(t.toUpperCase());
				System.out.println("*".repeat(50));
			}
		});
	}

}

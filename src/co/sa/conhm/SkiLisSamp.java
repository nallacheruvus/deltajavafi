package co.sa.conhm;

import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import co.sa.dbut.DbUtilsCls;
import co.sa.mods.RegAddView;

public class SkiLisSamp {
	public static void main(String[] args) {
		Supplier<String> sup=()->"This is a supplier";
		Supplier<List<RegAddView>> mySup=()->(new DbUtilsCls()).retRegAd();
		mySup.get().stream().forEach(n->{
			System.out.println(n);
		});
		BiPredicate<Integer, Integer> biPred=(a,b)->a+b>10;
		System.out.println(biPred.test(21, 1));
	}

	private static void concurHSkipLi() {
		ConcurrentNavigableMap<Integer, String> csMap=new ConcurrentSkipListMap<Integer, String>();
		int[] arr1=IntStream.rangeClosed(1, 6).toArray();
		List<String> arr2=(new DbUtilsCls()).retRegAd().stream().map(n->n.name()).collect(Collectors.toList());
		for (int i = 0; i < arr1.length; i++) {
			csMap.put(arr1[i], arr2.get(i));
		}
		System.out.println(csMap.ceilingEntry(2));
		System.out.println("*".repeat(50));
		NavigableSet ns=csMap.descendingKeySet();
		Iterator itr=ns.descendingIterator();
		itr.forEachRemaining(n->{
			System.out.println(n+" "+csMap.get(n));
		});
		System.out.println(csMap.firstEntry());
		System.out.println(csMap.lastEntry());
		System.out.println("*".repeat(50));
		System.out.println(csMap.pollFirstEntry());
		System.out.println(csMap.firstEntry());
		System.out.println("*".repeat(50));
		System.out.println(csMap.pollLastEntry());
		System.out.println(csMap.lastEntry());
	}
}

package co.sa.conhm;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import co.sa.dbut.DbUtilsCls;
import co.sa.mods.RegAddView;

public class MnClsCh {
	public static void main(String[] args) {
		List<RegAddView> li=(new DbUtilsCls()).retRegAd();
		ConcurrentHashMap<Integer, String> chm=new ConcurrentHashMap<Integer, String>();
		int[] arr1=IntStream.rangeClosed(1, 6).toArray();
		List<String> arr2=li.stream().map(n->n.name()).collect(Collectors.toList());
		for (int i = 0; i < arr1.length; i++) {
			chm.put(arr1[i], arr2.get(i));
		}
		Iterator itra=chm.entrySet().iterator();
		itra.forEachRemaining(n->{
			chm.put(22, "Jaya");
			chm.put(444444, "Hashmi");
			System.out.println(n.toString());
		});
	}
}

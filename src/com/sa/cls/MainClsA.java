package com.sa.cls;

import java.util.HashMap;
import java.util.Iterator;

public class MainClsA {

	public static void main(String[] args) {
		var map=new HashMap<Integer, String>();
		int[] arr1= {11,12,13,14,15};
		String[] arr2= {"a","e","i","o","u"};
		for (int i = 0; i < arr2.length; i++) {
			map.put(arr1[i],arr2[i]);
		}
		Iterator itr=map.entrySet().iterator();
		while(itr.hasNext()) {
//			map.put(16, "satish");
			var aa=itr.next();
			System.out.println(aa);
		}
	}

}

package com.collections1;

import java.util.HashMap;
import java.util.Map;

class product{
	
	@Override
	public String toString() {
		return "Mobile";
	}
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalized method called");
	}

}

public class TestweakHashmap {

	public static void main(String[] args) throws InterruptedException {
		Map<Object,String> map = new HashMap<>();
		product p = new product();
		map.put(p, "one pluse");
		System.out.println(map);
		p=null;
		System.gc();
		Thread.sleep(3000);
		System.out.println(map);
		

	}

}

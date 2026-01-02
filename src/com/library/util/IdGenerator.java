package com.library.util;
import java.util.Random;

public class IdGenerator {
	public static int StringGenerate() {
		Random r = new Random();
		return 100+r.nextInt(100);
		
	}
}

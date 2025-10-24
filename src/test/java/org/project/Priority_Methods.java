package org.project;

import org.testng.annotations.Test;

public class Priority_Methods {

	@Test(priority=1)
	public void method01() {
	System.out.println("Method -1");
}

@Test(priority=2)
	public void method02() {
	System.out.println("Method 2");
}
@Test
public void method3() {
	System.out.println("Method 3");

}
@Test(priority = -1)
public void method4() {
	System.out.println("Method 4");
		
}

@Test(priority= 3)
public void method5() {
	System.out.println("Method 5");
}
}

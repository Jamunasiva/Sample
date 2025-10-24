package org.project;

import org.junit.Test;
import org.testng.Assert;

public class AssertionExample {
	
@Test
public void testEqual() {
	String actualTitle ="Welcome to Testing";
	String exceptedTitle = "Welcome to TestNG";
	Assert.assertEquals(actualTitle, exceptedTitle,"Titles do not match");
}

@Test
public void testNotEqual() {
	int actual = 5;
	int expected = 10;
	Assert.assertNotEquals(actual, expected,"Values shoud not be equal");
}
@Test 
public void testTrueCondition() {
boolean isDisplayed = true;
Assert.assertTrue(isDisplayed,"Element is not diaplayed");
}

@Test
public void testFalseCondtition() {
	boolean isEditable =false;
	Assert.assertFalse(isEditable, "Element shoud not be editable");
}

@Test
public void testNullObject() {
	String str=null;
	Assert.assertNull(str, "Object is not Null");
			
}
	
@Test
public void testNotNullObject() {
	String str="TestNG Assertions";
	Assert.assertNotNull(str,"Object should not be null");
}
}

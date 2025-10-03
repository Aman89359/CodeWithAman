package configurationAnnotation;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class mainScript extends crossBrowsing {
@Test
public void Script() {
	
	Reporter.log("create organization",true);
}
@Test
public void script2() {
	Reporter.log("create product",true);
}
@Test
public void script3() {
	Reporter.log("create document",true);
}
}

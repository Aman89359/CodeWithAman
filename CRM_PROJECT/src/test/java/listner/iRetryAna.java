package listner;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class iRetryAna implements IRetryAnalyzer {

	int count = 0;
	int initCount = 7;

	@Override
	public boolean retry(ITestResult result) {
		if (count < initCount) {
			count++;
			return true;
		} else {
			return false;
		}

	}
}

package listeners;

import utils.ScreenshotUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        ScreenshotUtils.captureScreenshot(result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Execution Completed");
    }
}
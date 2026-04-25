package utils;

import db.DbManager;
import org.testng.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TestResultListener implements ITestListener, ISuiteListener{
    private static final Map<String, String> results = new ConcurrentHashMap<>();

    private void setResult(ITestResult result, String status) {
        String testName;

        Object[] parameters = result.getParameters();
        if (parameters != null && parameters.length > 0) {
            testName = String.valueOf(parameters[0]);
        } else {
            String description = result.getMethod().getDescription();
            testName = (description != null && !description.isEmpty())
                    ? description
                    : result.getMethod().getMethodName();
        }

        results.put(testName, status);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        setResult(result, "PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        setResult(result, "FAILED");
    }

    @Override
    public void onFinish(ISuite suite) {
        DbManager.createNewTable();
        results.forEach(DbManager::saveTestResult);
    }
}

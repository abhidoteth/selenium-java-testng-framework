package io.github.abhidoteth.core;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/** Retries a failed test up to Config.RETRIES times (0 locally, 1 on CI). */
public class RetryOnce implements IRetryAnalyzer {

    private int attempts = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (attempts < Config.RETRIES) {
            attempts++;
            System.out.println("Retrying " + result.getName() + " (attempt " + (attempts + 1) + ")");
            return true;
        }
        return false;
    }
}

package com.epariksha;

import java.util.List;
import java.util.Map;

import org.testng.IReporter;
import org.testng.IResultMap;
import org.testng.ISuite;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.xml.XmlSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentRepo implements IReporter {

    private ExtentReports extent;

    @Override
    public void generateReport(List<XmlSuite> xmlSuites, List<ISuite> suites, String outputDirectory) {
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter(outputDirectory + "/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);

        for (ISuite suite : suites) {
            Map<String, ISuiteResult> result = suite.getResults();

            for (ISuiteResult r : result.values()) {
                ITestContext context = r.getTestContext();

                buildTestNodes(context.getPassedTests(), "PASS");
                buildTestNodes(context.getFailedTests(), "FAIL");
                buildTestNodes(context.getSkippedTests(), "SKIP");
            }
        }

        extent.flush();
    }

    private void buildTestNodes(IResultMap tests, String status) {
        if (tests.size() > 0) {
            for (ITestResult result : tests.getAllResults()) {
                ExtentTest test = extent.createTest(result.getMethod().getMethodName());

                for (String group : result.getMethod().getGroups())
                    test.assignCategory(group);

                if (result.getThrowable() != null) {
                    test.fail(result.getThrowable());
                } else {
                    if (status.equalsIgnoreCase("PASS")) {
                        test.pass("Test passed");
                    } else if (status.equalsIgnoreCase("FAIL")) {
                        test.fail("Test failed");
                    } else {
                        test.skip("Test skipped");
                    }
                }
            }
        }
    }
}
package com.college.tests;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterSuite;

public class BaseTest {

    protected static WebDriver driver;

    private static HttpServer localServer;
    protected static String pageUrl;

    // Start browser and local server once for the complete TestNG suite.
    @BeforeSuite(alwaysRun = true)
    public void setUpSuite() throws Exception {
        if (driver != null) {
            return;
        }

        localServer = HttpServer.create(
                new InetSocketAddress("127.0.0.1", 0), 0);

        localServer.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();

            if ("/college-info".equals(path)) {
                byte[] infoPage = ("<!DOCTYPE html><html><head><title>College Information</title></head>"
                        + "<body><h1>Welcome to our college</h1></body></html>")
                        .getBytes(java.nio.charset.StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                exchange.sendResponseHeaders(200, infoPage.length);
                try {
                    exchange.getResponseBody().write(infoPage);
                } finally {
                    exchange.close();
                }
                return;
            }

            byte[] page;
            try (InputStream input = BaseTest.class.getClassLoader()
                    .getResourceAsStream("college-registration.html")) {
                if (input == null) {
                    exchange.sendResponseHeaders(404, -1);
                    exchange.close();
                    return;
                }
                page = input.readAllBytes();
            } catch (IOException exception) {
                exchange.sendResponseHeaders(500, -1);
                exchange.close();
                return;
            }

            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.getResponseHeaders().set("Cache-Control", "no-store");
            exchange.sendResponseHeaders(200, page.length);
            try {
                exchange.getResponseBody().write(page);
            } finally {
                exchange.close();
            }
        });

        localServer.start();
        pageUrl = "http://127.0.0.1:" + localServer.getAddress().getPort() + "/";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(pageUrl);

        System.out.println("Browser and Local Server Started");
    }

    // Reload the registration page before every @Test method.
    @BeforeMethod(alwaysRun = true)
    public void resetPage() {
        driver.get(pageUrl);
    }

    // Close browser and server after all tests finish.
    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }

        if (localServer != null) {
            localServer.stop(0);
            localServer = null;
        }

        System.out.println("Browser and Local Server Closed");
    }
}

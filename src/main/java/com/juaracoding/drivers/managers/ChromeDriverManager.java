package com.juaracoding.drivers.managers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeDriverManager {
    public static WebDriver make(){
        System.setProperty("`webdriver`.chrome.driver", "C:\\chrome-win64\\chromedriver-win64\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\chrome-win64\\chrome.exe");
        options.addArguments("--start-maximized");
        return new ChromeDriver(options);
    }
}
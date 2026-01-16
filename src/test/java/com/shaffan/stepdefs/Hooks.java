package com.shaffan.stepdefs;

import com.shaffan.utils.ConfigReader;
import com.shaffan.utils.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	@Before
	public void setup() {
		// Just like your BaseTest!
        String browser = ConfigReader.getProperty("browser");
        DriverFactory.initDriver(browser, false); // Initialize
	}

	@After
	public void tearDown() {
		DriverFactory.tearDown();
	}
	
}

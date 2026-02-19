package com.automation.hooks;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

/**
 * Cucumber Spring Configuration
 * Selenium SpringBoot Automation Framework
 * This class configures Spring context for Cucumber tests
 * Required to resolve: io.cucumber.core.backend.CucumberBackendException
 */
@CucumberContextConfiguration
@SpringBootTest
public class CucumberSpringConfiguration {
    // Spring context configuration for Cucumber
    // This class acts as a bridge between Cucumber and Spring Boot
}

